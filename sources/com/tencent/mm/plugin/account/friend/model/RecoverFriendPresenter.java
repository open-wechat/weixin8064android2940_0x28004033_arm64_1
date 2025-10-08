package com.tencent.mm.plugin.account.friend.model;

import android.app.Activity;
import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.RecoverAccountFriendEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.account.friend.widget.RecoverFriendSortView;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r3;
import dl.kq;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import nz0.i;
import rd5.t0;
import rg0.j1;
import rz0.c2;
import rz0.h1;
import rz0.x1;
import rz0.y1;
import tw4.e1;
import vw4.m;
import vw4.n;
import wq4.ca3;
import wq4.da3;
import xu4.a0;
import yz0.e;

/* loaded from: classes7.dex */
public class RecoverFriendPresenter extends IListener<RecoverAccountFriendEvent> implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final Activity f68875d;

    /* renamed from: e, reason: collision with root package name */
    public RecoverFriendSortView f68876e;

    /* renamed from: f, reason: collision with root package name */
    public r3 f68877f;

    /* renamed from: g, reason: collision with root package name */
    public String f68878g;

    /* renamed from: h, reason: collision with root package name */
    public String f68879h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f68880i;

    /* renamed from: m, reason: collision with root package name */
    public int f68881m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f68882n;

    /* renamed from: o, reason: collision with root package name */
    public final AtomicInteger f68883o;

    public RecoverFriendPresenter(Activity activity) {
        super(b0.f50648d);
        this.f68880i = new ArrayList();
        this.f68881m = 65;
        this.f68883o = new AtomicInteger();
        this.f68875d = activity;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        RecoverAccountFriendEvent recoverAccountFriendEvent = (RecoverAccountFriendEvent) iEvent;
        Integer numValueOf = Integer.valueOf(recoverAccountFriendEvent.f52015g.f213433b);
        kq kqVar = recoverAccountFriendEvent.f52015g;
        m2.j("MicroMsg.RecoverFriendPresenter", "received RecoverAccountFriendEvent type %d, username %s", numValueOf, kqVar.f213432a);
        if (kqVar.f213433b == 1 && !x8.K0(kqVar.f213432a)) {
            Iterator it = this.f68880i.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                n nVar = (n) it.next();
                if (kqVar.f213432a.equals(((x1) nVar.f387048b).f351052a.field_encryptUsername)) {
                    ((x1) nVar.f387048b).f351052a = y1.a(this.f68878g, kqVar.f213432a);
                    m mVar = this.f68876e.f186276g;
                    mVar.c(mVar.f387044d);
                    break;
                }
            }
        }
        return true;
    }

    public final void d(int i16) {
        m2.j("MicroMsg.RecoverFriendPresenter", "do next scene, oldWx %s,seq %d", this.f68878g, Integer.valueOf(i16));
        j1.d().g(new h1(this.f68878g, i16, this.f68879h));
        if (this.f68877f == null) {
            Activity activity = this.f68875d;
            this.f68877f = e1.P(activity, "", activity.getString(R.string.f46440vy), false, false, null);
        }
    }

    public final void e() {
        Cursor cursorRawQuery = ((i) ((e) n0.c(e.class))).aa().rawQuery("SELECT COUNT(oldUsername) FROM OldAccountFriend WHERE oldUsername = " + a0.q(this.f68878g), new String[0]);
        if (cursorRawQuery != null) {
            try {
                i = cursorRawQuery.moveToFirst() ? cursorRawQuery.getInt(0) : 0;
            } finally {
                cursorRawQuery.close();
            }
        }
        m2.j("MicroMsg.RecoverFriendPresenter", "totalCount %d", Integer.valueOf(i));
        int i16 = this.f68881m;
        ArrayList arrayList = this.f68880i;
        if (i16 != 65 || i >= 20) {
            do {
                f();
                if (arrayList.size() >= 20) {
                    return;
                }
            } while (this.f68881m <= 91);
            return;
        }
        ArrayList arrayList2 = (ArrayList) y1.b(this.f68878g, -1);
        if (!arrayList2.isEmpty()) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                x1 x1Var = (x1) it.next();
                n nVar = new n();
                nVar.f387048b = x1Var;
                int i17 = x1Var.f351052a.field_showHead;
                if (i17 < 65 || i17 > 90) {
                    nVar.f387047a = "#";
                } else {
                    nVar.f387047a = "" + ((char) i17);
                }
                arrayList.add(nVar);
            }
            this.f68876e.e(arrayList);
        }
        this.f68881m = 92;
    }

    public final void f() {
        ArrayList arrayList;
        do {
            int i16 = this.f68881m;
            if (i16 > 91) {
                return;
            }
            List listB = y1.b(this.f68878g, i16);
            this.f68881m++;
            arrayList = (ArrayList) listB;
        } while (arrayList.isEmpty());
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            ArrayList arrayList2 = this.f68880i;
            if (!zHasNext) {
                this.f68876e.e(arrayList2);
                return;
            }
            x1 x1Var = (x1) it.next();
            n nVar = new n();
            nVar.f387048b = x1Var;
            int i17 = x1Var.f351052a.field_showHead;
            if (i17 < 65 || i17 > 90) {
                nVar.f387047a = "#";
            } else {
                nVar.f387047a = "" + ((char) i17);
            }
            arrayList2.add(nVar);
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.RecoverFriendPresenter", "errType %d, errCode %d, errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 != 0 || i17 != 0) {
            e();
            r3 r3Var = this.f68877f;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            if (x8.K0(str)) {
                str = this.f68875d.getString(R.string.f46362to);
            }
            e1.S(this.f68875d, str);
            return;
        }
        h1 h1Var = (h1) n1Var;
        o oVar = h1Var.f350936d;
        f fVar = oVar.f66621b.f66604a;
        boolean z16 = ((da3) fVar).f397247e;
        this.f68882n = z16;
        LinkedList linkedList = ((da3) fVar).f397246d;
        String str2 = ((ca3) oVar.f66620a.f66594a).f396276d;
        m2.j("MicroMsg.RecoverFriendPresenter", "hasContinue %s, oldAccount friend %d", Boolean.valueOf(z16), Integer.valueOf(linkedList.size()));
        if (!this.f68878g.equals(str2)) {
            m2.s("MicroMsg.RecoverFriendPresenter", "(%s,%s), not my old username, ignore", this.f68878g, str2);
            return;
        }
        this.f68883o.getAndIncrement();
        ((t0) t0.f344539d).h(new c2(this, str2, linkedList), "Insert_Old_Account_Friend");
        if (this.f68882n) {
            d(h1Var.f350938f);
            return;
        }
        if (this.f68883o.get() == 0) {
            m2.j("MicroMsg.RecoverFriendPresenter", "all insert tasks are finished!", null);
            r3 r3Var2 = this.f68877f;
            if (r3Var2 != null) {
                r3Var2.dismiss();
            }
            e();
        }
    }
}
