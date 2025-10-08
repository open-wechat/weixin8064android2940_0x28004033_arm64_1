package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderVideoGreenSeekBar;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes2.dex */
public final class c6 implements to.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f125947a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderBulletUIC f125948b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ sf2.r1 f125949c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e32.c0 f125950d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e32.l0 f125951e;

    public c6(c75.s0 s0Var, FinderBulletUIC finderBulletUIC, sf2.r1 r1Var, e32.c0 c0Var, e32.l0 l0Var) {
        this.f125947a = s0Var;
        this.f125948b = finderBulletUIC;
        this.f125949c = r1Var;
        this.f125950d = c0Var;
        this.f125951e = l0Var;
    }

    @Override // to.o
    public void a(uo.a danmaku, xo.m touchPoint, xo.d dVar) throws JSONException, Resources.NotFoundException {
        Class cls;
        jz jzVar;
        FinderBulletUIC finderBulletUIC;
        View viewN;
        e32.l0 bulletManager;
        sh shVarF3;
        e32.l0 bulletManager2;
        kotlin.jvm.internal.o.g(danmaku, "danmaku");
        kotlin.jvm.internal.o.g(touchPoint, "touchPoint");
        Object obj = danmaku.f374547y;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.bullet.FinderBulletInfo");
        e32.c cVar = (e32.c) obj;
        Context context = this.f125947a.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar2 = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar2 != null ? jzVar2.J3() : null;
        float f16 = touchPoint.f425686d + (danmaku.f374543u / 2.0f);
        float f17 = touchPoint.f425687e + danmaku.f374544v;
        if (f16 <= 0.0f || f17 <= 0.0f) {
            com.tencent.mm.sdk.platformtools.m2.s("FinderBulletUIC", "danmakuClick: error xOffset=" + f16 + ", yOffset=" + f17, null);
            return;
        }
        e32.y yVar = e32.y.f218296a;
        Activity context2 = this.f125948b.getContext();
        d05.u uVar = d05.u.f207372a;
        al2 al2VarJ32 = ((jz) uVar.b(this.f125948b.getContext()).a(jz.class)).J3();
        JSONObject jSONObject = new JSONObject();
        sf2.r1 r1Var = this.f125949c;
        jSONObject.put("bs_id", ah0.v.t(cVar.f218146a.getLong(0)));
        jSONObject.put("feedid", ah0.v.t(r1Var.getItemId()));
        yVar.a(context2, al2VarJ32, "bullet_screen", true, jSONObject, this.f125948b.O3(), cVar.f218146a.getInteger(6));
        oh5.l[] lVarArr = new oh5.l[8];
        lVarArr[0] = new oh5.l("bs_id", ah0.v.t(cVar.f218146a.getLong(0)));
        lVarArr[1] = new oh5.l("feed_id", ah0.v.t(this.f125949c.getItemId()));
        String string = cVar.f218146a.getString(2);
        if (string == null) {
            string = "";
        }
        lVarArr[2] = new oh5.l("bs_content", string);
        lVarArr[3] = new oh5.l("bs_createtime", Long.valueOf(cVar.f218146a.getInteger(4)));
        e32.c0 c0Var = this.f125948b.f125472r;
        long j16 = 0;
        long j17 = 1000;
        lVarArr[4] = new oh5.l("post_play_sec", Integer.valueOf((int) (((c0Var == null || (bulletManager2 = c0Var.getBulletManager()) == null) ? 0L : bulletManager2.f218208g) / j17)));
        lVarArr[5] = new oh5.l("screen_type", Integer.valueOf(this.f125948b.getContext().getResources().getConfiguration().orientation == 2 ? 1 : 2));
        lVarArr[6] = new oh5.l("bs_type", 1);
        lVarArr[7] = new oh5.l("post_play_times", Integer.valueOf(((to2.i2) uVar.e(dz0.w6.class).a(to2.i2.class)).B3(this.f125949c.getItemId()) + 1));
        String strA = j42.j.a(ph5.c1.j(lVarArr));
        fk2.i0 i0Var = fk2.i0.f230361a;
        Activity context3 = this.f125948b.getContext();
        kotlin.jvm.internal.o.g(context3, "context");
        if (context3 instanceof MMFragmentActivity) {
            cls = jz.class;
            jzVar = (jz) d05.z.f207384a.a((AppCompatActivity) context3).a(cls);
        } else {
            cls = jz.class;
            jzVar = null;
        }
        Class cls2 = cls;
        fk2.i0.h(i0Var, jzVar != null ? jzVar.J3() : null, this.f125949c.getFeedObject(), 49, j42.j.a(ph5.c1.j(new oh5.l("feedActionType", 49), new oh5.l("strValue", strA))), 0, null, 48, null);
        uo.h hVar = danmaku instanceof uo.h ? (uo.h) danmaku : null;
        if (hVar != null) {
            FinderBulletUIC finderBulletUIC2 = this.f125948b;
            c75.s0 s0Var = this.f125947a;
            e32.c0 c0Var2 = this.f125950d;
            al2 al2VarJ33 = al2VarJ3;
            sf2.r1 feed = this.f125949c;
            e32.l0 l0Var = this.f125951e;
            com.tencent.mm.sdk.platformtools.m2.j("FinderBulletUIC", "danmakuClick: xOffset=" + f16 + ", yOffset=" + f17 + ", info=" + cVar + ", touchPoint=" + touchPoint + ", feedId=" + ah0.v.t(finderBulletUIC2.f125474t), null);
            wo.n nVar = hVar.E;
            kotlin.jvm.internal.o.e(nVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.bullet.BulletViewHolder");
            e32.b bVar = (e32.b) nVar;
            cVar.f218146a.getInteger(6);
            bVar.f218137d.setBackgroundResource(R.drawable.f38371wq);
            danmaku.f374546x = true;
            bVar.f218142i.setOnClickListener(new z5(finderBulletUIC2, feed, cVar, bVar, l0Var, danmaku));
            FinderFullSeekBarLayout finderFullSeekBarLayout = (FinderFullSeekBarLayout) s0Var.n(R.id.ghd);
            if (finderFullSeekBarLayout == null) {
                finderBulletUIC = finderBulletUIC2;
                FinderVideoGreenSeekBar finderVideoGreenSeekBar = (FinderVideoGreenSeekBar) s0Var.n(R.id.frt);
                if (finderVideoGreenSeekBar != null && !finderVideoGreenSeekBar.f122924q1) {
                    xm2.n9.j(finderVideoGreenSeekBar, "bulletClick", false, 2, null);
                }
            } else if (finderFullSeekBarLayout.isSeekMode) {
                finderBulletUIC = finderBulletUIC2;
            } else {
                xm2.n9.j(finderFullSeekBarLayout, "bulletClick", false, 2, null);
                finderBulletUIC = finderBulletUIC2;
                finderBulletUIC.M3(s0Var, true);
            }
            to.p pVarC = c0Var2.getBulletManager().c();
            pVarC.h(true);
            pVarC.e();
            di diVar = (di) uVar.c(finderBulletUIC.getActivity()).e(di.class);
            boolean zG3 = diVar != null ? diVar.G3() : false;
            if (!zG3) {
                viewN = s0Var.n(R.id.b1y);
            } else if (diVar == null || (shVarF3 = diVar.F3()) == null || (viewN = shVarF3.getBulletStubView()) == null) {
                return;
            }
            View view = viewN;
            AppCompatActivity activity = finderBulletUIC.getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
            MMFragmentActivity mMFragmentActivity = (MMFragmentActivity) activity;
            kotlin.jvm.internal.o.d(view);
            wq4.sm bulletInfo = cVar.f218146a;
            boolean zO3 = finderBulletUIC.O3();
            e32.c0 c0Var3 = finderBulletUIC.f125472r;
            if (c0Var3 != null && (bulletManager = c0Var3.getBulletManager()) != null) {
                j16 = bulletManager.f218208g;
            }
            int i16 = (int) (j16 / j17);
            e32.c0 c0Var4 = finderBulletUIC.f125472r;
            e32.l0 bulletManager3 = c0Var4 != null ? c0Var4.getBulletManager() : null;
            a6 a6Var = new a6(bVar, cVar, danmaku, s0Var, finderBulletUIC, l0Var);
            b6 b6Var = new b6(c0Var2, danmaku);
            kotlin.jvm.internal.o.g(feed, "feed");
            kotlin.jvm.internal.o.g(bulletInfo, "bulletInfo");
            e32.x.f218291c = false;
            com.tencent.mm.modelbase.i iVar = e32.x.f218292d;
            if (iVar != null) {
                iVar.e();
            }
            qp2.f fVar = e32.x.f218293e;
            if (fVar != null) {
                fVar.b();
            }
            e32.x.f218292d = null;
            e32.x.f218293e = null;
            ArrayList arrayList = new ArrayList();
            if (al2VarJ33 == null) {
                al2VarJ33 = ((jz) d05.z.f207384a.a(mMFragmentActivity).a(cls2)).J3();
            }
            view.getLocationInWindow(new int[2]);
            int i17 = (int) (r2[0] + f16);
            int i18 = (int) (r2[1] + f17);
            e32.v vVar = new e32.v(bulletInfo, mMFragmentActivity, arrayList, al2VarJ33, feed, bulletManager3, zO3, zG3);
            e32.s sVar = new e32.s(bulletInfo, mMFragmentActivity, feed, s0Var, al2VarJ33, view, zO3, bulletManager3, zG3, f16, f17, i16, a6Var, b6Var);
            e32.w wVar = new e32.w(a6Var);
            if (i17 <= 0 || i18 <= 0) {
                return;
            }
            o55.r rVar = e32.x.f218290b;
            if (rVar != null) {
                rVar.a();
            }
            o55.r rVar2 = new o55.r(view.getContext());
            rVar2.C = true;
            rVar2.U = true;
            rVar2.L = wVar;
            rVar2.X = new e32.u(rVar2);
            e32.x.f218290b = rVar2;
            rVar2.f(view, vVar, sVar, i17, i18);
        }
    }

    @Override // to.o
    public void b(boolean z16) {
    }

    @Override // to.o
    public void c(List list) {
    }
}
