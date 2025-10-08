package wa2;

import android.content.res.AssetManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import md2.k4;
import qb2.h4;
import s65.i2;
import s65.x5;
import wq4.fv1;
import wq4.o76;
import x52.nl;

/* loaded from: classes3.dex */
public class j implements o92.a {

    /* renamed from: a */
    public final ViewGroup f390141a;

    /* renamed from: b */
    public final String f390142b;

    /* renamed from: c */
    public final String f390143c;

    /* renamed from: d */
    public final String f390144d;

    /* renamed from: e */
    public final String f390145e;

    /* renamed from: f */
    public final String f390146f;

    /* renamed from: g */
    public final MMPAGView f390147g;

    /* renamed from: h */
    public final TextView f390148h;

    /* renamed from: i */
    public String f390149i;

    public j(ViewGroup root) {
        kotlin.jvm.internal.o.g(root, "root");
        this.f390141a = root;
        this.f390142b = "MultiBattleResultBarWidget_" + hashCode();
        this.f390143c = "finder_live_pk_result_win.pag";
        this.f390144d = "finder_live_pk_result_win_en.pag";
        this.f390145e = "finder_live_pk_result_win_streak.pag";
        this.f390146f = "finder_live_pk_result_win_streak_en.pag";
        View viewFindViewById = root.findViewById(R.id.eoi);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f390147g = (MMPAGView) viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.eog);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f390148h = textView;
        textView.setTextSize(1, 24.0f);
        k4.f304092a.a3(textView);
    }

    @Override // o92.a
    public void a(boolean z16) {
        m2.j(this.f390142b, "battleStart withAnim:" + z16, null);
        this.f390147g.setVisibility(8);
        this.f390148h.setVisibility(8);
    }

    @Override // o92.a
    public void b(boolean z16, h4 h4Var) {
        xd2.k kVar;
        ArrayList arrayList;
        Object next;
        Object next2;
        oh5.f0 f0Var = null;
        m2.j(this.f390142b, "battleEnd bindCurrentUserSdkId: " + this.f390149i + " curBattle:" + h4Var, null);
        if (h4Var != null) {
            List list = h4Var.f334443j;
            synchronized (list) {
                arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((fv1) obj).getInteger(2) == 1) {
                        arrayList.add(obj);
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                LinkedList list2 = ((fv1) it.next()).getList(0);
                kotlin.jvm.internal.o.f(list2, "getMembers(...)");
                synchronized (list2) {
                    Iterator it5 = list2.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            next = it5.next();
                            if (kotlin.jvm.internal.o.b(((o76) next).getString(1), this.f390149i)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                }
                o76 o76Var = (o76) next;
                if (o76Var != null) {
                    List list3 = h4Var.f334439f;
                    synchronized (list3) {
                        Iterator it6 = list3.iterator();
                        while (true) {
                            if (it6.hasNext()) {
                                next2 = it6.next();
                                if (kotlin.jvm.internal.o.b(((xd2.k) next2).f422671a, o76Var.getString(0))) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                    }
                    kVar = (xd2.k) next2;
                    if (kVar != null) {
                        break;
                    }
                }
            }
            kVar = null;
        } else {
            kVar = null;
        }
        if (kVar != null) {
            int i16 = kVar.f422674d;
            String str = i16 > 1 ? k2.j() ? this.f390145e : this.f390146f : k2.j() ? this.f390143c : this.f390144d;
            m2.j(this.f390142b, "battleEnd pagRes:" + str + ", winningStreakCount:" + i16, null);
            this.f390148h.setVisibility(8);
            this.f390141a.setVisibility(0);
            if (!(str == null || str.length() == 0)) {
                s65.k2 k2Var = s65.k2.f352543a;
                i2[] i2VarArr = i2.f352507d;
                this.f390147g.o(nl.f420402a.a(x5.V));
                MMPAGView mMPAGView = this.f390147g;
                AssetManager assets = this.f390141a.getContext().getAssets();
                kotlin.jvm.internal.o.f(assets, "getAssets(...)");
                mMPAGView.k(assets, str);
                this.f390147g.setVisibility(0);
                this.f390147g.g();
                this.f390147g.d();
                if (i16 > 1) {
                    this.f390148h.setVisibility(0);
                    this.f390148h.setText("x" + i16);
                    this.f390148h.setAlpha(0.0f);
                    this.f390148h.animate().alpha(1.0f).setListener(null).setDuration(500L).setInterpolator(new AccelerateInterpolator()).setStartDelay(500L).start();
                }
            }
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            this.f390147g.setVisibility(8);
            this.f390148h.setVisibility(8);
        }
    }

    public final void c(String userName, String userId) {
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(userId, "userId");
        this.f390149i = userId;
        m2.j(this.f390142b, "onBind userName: " + userName + " userId: " + userId, null);
        reset();
    }

    @Override // o92.a
    public View h() {
        return this.f390141a;
    }

    @Override // o92.a
    public void reset() {
        m2.j(this.f390142b, "reset", null);
        MMPAGView mMPAGView = this.f390147g;
        mMPAGView.n();
        mMPAGView.setVisibility(8);
        this.f390148h.setVisibility(8);
        this.f390141a.setVisibility(8);
    }
}
