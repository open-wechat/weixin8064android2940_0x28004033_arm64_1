package b13;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.widget.ListAdapter;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.MMHorList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class w {

    /* renamed from: a */
    public final MMHorList f11064a;

    /* renamed from: b */
    public final Context f11065b;

    /* renamed from: c */
    public s f11066c;

    /* renamed from: d */
    public int f11067d;

    /* renamed from: e */
    public final q3 f11068e = new q3(Looper.getMainLooper());

    /* renamed from: f */
    public v f11069f = null;

    public w(Context context, View view, String str) {
        this.f11065b = context;
        this.f11064a = (MMHorList) view;
        LinkedList<String> linkedListB = x03.j0.ya().b(str);
        linkedListB.size();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (String str2 : linkedListB) {
            if (!x8.K0(str2)) {
                arrayList.add(new u(this, str2));
                arrayList2.add(str2);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            u uVar = (u) it.next();
            if (uVar.f11060b) {
                uVar.b();
            }
        }
        this.f11067d = is4.a.b(this.f11065b, 60);
        MMHorList mMHorList = this.f11064a;
        mMHorList.setOverScrollEnabled(true);
        mMHorList.setItemWidth(this.f11067d);
        mMHorList.setCenterInParent(true);
        mMHorList.setOnItemClickListener(new q(this));
        s sVar = new s(this, arrayList);
        this.f11066c = sVar;
        mMHorList.setAdapter((ListAdapter) sVar);
        b(arrayList2);
        mMHorList.invalidate();
        this.f11066c.notifyDataSetChanged();
    }

    public void a(String str) {
        if (this.f11066c.c(str)) {
            this.f11066c.a(str).b();
            this.f11066c.notifyDataSetChanged();
            MMHorList mMHorList = this.f11064a;
            mMHorList.invalidate();
            if (mMHorList.getIsTouching() || x8.K0(str)) {
                return;
            }
            s sVar = this.f11066c;
            int i16 = 0;
            while (true) {
                ArrayList arrayList = sVar.f11053d;
                if (i16 >= arrayList.size()) {
                    i16 = -1;
                    break;
                } else if (((u) arrayList.get(i16)).f11059a.equals(str)) {
                    break;
                } else {
                    i16++;
                }
            }
            if (i16 != -1) {
                int i17 = this.f11067d * i16;
                int currentPosition = mMHorList.getCurrentPosition();
                if (i17 >= currentPosition) {
                    int i18 = this.f11067d * 3;
                    currentPosition = i17 > currentPosition + i18 ? i17 - i18 : 0;
                }
                this.f11068e.post(new r(this, i16 != 0 ? currentPosition : 0));
            }
        }
    }

    public void b(ArrayList arrayList) {
        ArrayList arrayList2;
        arrayList.size();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        s sVar = this.f11066c;
        sVar.getClass();
        ArrayList arrayList5 = new ArrayList();
        Iterator it = sVar.f11053d.iterator();
        while (it.hasNext()) {
            arrayList5.add(((u) it.next()).f11059a);
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            String str = (String) it5.next();
            if (arrayList5.indexOf(str) == -1) {
                arrayList3.add(str);
            }
        }
        Iterator it6 = arrayList5.iterator();
        while (it6.hasNext()) {
            String str2 = (String) it6.next();
            if (arrayList.indexOf(str2) == -1) {
                arrayList4.add(str2);
            }
        }
        arrayList3.size();
        arrayList4.size();
        int size = arrayList3.size();
        MMHorList mMHorList = this.f11064a;
        if (size > 0) {
            Iterator it7 = arrayList3.iterator();
            while (it7.hasNext()) {
                String str3 = (String) it7.next();
                if (!this.f11066c.c(str3)) {
                    u uVar = new u(this, str3);
                    s sVar2 = this.f11066c;
                    sVar2.f11053d.add(uVar);
                    sVar2.notifyDataSetChanged();
                    mMHorList.invalidate();
                }
            }
        }
        if (arrayList4.size() > 0) {
            Iterator it8 = arrayList4.iterator();
            while (it8.hasNext()) {
                String str4 = (String) it8.next();
                if (this.f11066c.c(str4)) {
                    s sVar3 = this.f11066c;
                    int i16 = 0;
                    while (true) {
                        arrayList2 = sVar3.f11053d;
                        if (i16 >= arrayList2.size()) {
                            i16 = -1;
                            break;
                        } else if (((u) arrayList2.get(i16)).f11059a.equals(str4)) {
                            break;
                        } else {
                            i16++;
                        }
                    }
                    if (i16 != -1) {
                        arrayList2.remove(i16);
                        sVar3.notifyDataSetChanged();
                    }
                    mMHorList.invalidate();
                }
            }
        }
    }

    public void c() {
        s sVar = this.f11066c;
        Iterator it = sVar.f11053d.iterator();
        while (it.hasNext()) {
            ((u) it.next()).a();
        }
        sVar.notifyDataSetChanged();
        this.f11064a.invalidate();
    }
}
