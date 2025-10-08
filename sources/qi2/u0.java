package qi2;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.i50;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import dz0.w6;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.coroutines.Continuation;
import wq4.ag2;

/* loaded from: classes9.dex */
public final class u0 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public String f337439d;

    /* renamed from: e, reason: collision with root package name */
    public qp2.f f337440e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f337441f;

    /* renamed from: g, reason: collision with root package name */
    public m f337442g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f337443h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f337444i;

    /* renamed from: m, reason: collision with root package name */
    public final Set f337445m;

    /* renamed from: n, reason: collision with root package name */
    public final ht4.o0 f337446n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f337439d = "";
        this.f337445m = new LinkedHashSet();
        this.f337446n = new m0(this);
    }

    public final void B3(View view, String str) {
        boolean z16;
        kotlin.jvm.internal.o.g(view, "view");
        m mVar = this.f337442g;
        if (mVar == null) {
            return;
        }
        int i16 = mVar.i();
        long jM = mVar.m();
        String strO = mVar.o();
        boolean zP = mVar.p();
        boolean zQ = mVar.q();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (z16 || i16 <= 0 || jM == 0) {
            return;
        }
        dl2.d0 d0Var = dl2.d0.f214826a;
        Long l16 = (Long) dl2.d0.f214827b.get(Long.valueOf(jM));
        if (l16 != null && SystemClock.elapsedRealtime() - l16.longValue() > 10000) {
            Context context = view.getContext();
            int i17 = c4.f198366n;
            b4 b4Var = new b4(context);
            b4Var.f198353c = view.getContext().getString(R.string.lq8);
            b4Var.b(R.raw.icons_filled_info);
            b4Var.c();
            m2.j("Finder.FinderPaidCollectionPayUIC", "collectionWaiting", null);
            return;
        }
        Context context2 = view.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        if (kotlin.jvm.internal.o.b(strO, np2.c.e(context2))) {
            m2.j("Finder.FinderPaidCollectionPayUIC", "is author", null);
            return;
        }
        if (d0Var.b(jM) == null) {
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new o0(this, view, i16, jM, strO, zP, zQ, str, null), 3, null);
            return;
        }
        Context context3 = view.getContext();
        int i18 = c4.f198366n;
        b4 b4Var2 = new b4(context3);
        b4Var2.f198353c = mVar.p() ? view.getContext().getString(R.string.lq6) : view.getContext().getString(R.string.mgy);
        b4Var2.b(R.raw.icons_filled_info);
        b4Var2.c();
        m2.j("Finder.FinderPaidCollectionPayUIC", "collectionDuplicate", null);
    }

    public final Object C3(Context context, byte[] bArr, String str, int i16, int i17, boolean z16, Continuation continuation) {
        boolean zBooleanValue;
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = nVar;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ge4.l lVar = new ge4.l(i16, (FragmentActivity) context, new p0(z16, h0Var), new q0(h0Var), new r0(h0Var));
        lVar.f237858f = ge4.k.f237850e;
        kotlin.jvm.internal.o.g(str, "<set-?>");
        lVar.f237859g = bArr;
        String string = context.getString(z16 ? R.string.lq9 : R.string.mgz);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        lVar.f237860h = string;
        String string2 = context.getString(z16 ? R.string.lqc : R.string.f47267mh1);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        lVar.f237861i = string2;
        lVar.f237862j = i17;
        String string3 = context.getString(R.string.m7p);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        lVar.f237865m = string3;
        String string4 = context.getString(R.string.m9s);
        kotlin.jvm.internal.o.f(string4, "getString(...)");
        lVar.f237866n = string4;
        if (z16) {
            Object objM = rg0.j1.u().d().m(y2.USERINFO_FINDER_COURSE_PAY_BOOLEAN_SYNC, Boolean.FALSE);
            kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
            zBooleanValue = ((Boolean) objM).booleanValue();
        } else {
            Object objM2 = rg0.j1.u().d().m(y2.USERINFO_FINDER_DRAMA_PAY_BOOLEAN_SYNC, Boolean.FALSE);
            kotlin.jvm.internal.o.e(objM2, "null cannot be cast to non-null type kotlin.Boolean");
            zBooleanValue = ((Boolean) objM2).booleanValue();
        }
        lVar.f237867o = zBooleanValue;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(context.getString(R.string.emb));
        sb6.append("<_wc_custom_link_ href=\"https://support.weixin.qq.com/cgi-bin/mmsupportacctnodeweb-bin/pages/je7sPQCSulh7U9KS\">");
        sb6.append(context.getString(z16 ? R.string.f47243lq4 : R.string.mgx));
        sb6.append("</_wc_custom_link_>");
        String string5 = sb6.toString();
        kotlin.jvm.internal.o.f(string5, "toString(...)");
        lVar.f237868p = string5;
        ((df4.y) ((af4.i) rg0.j1.s(af4.i.class))).getClass();
        new cf4.u(lVar).f();
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object D3(wq4.al2 r32, int r33, long r34, java.lang.String r36, java.lang.String r37, java.lang.String r38, kotlin.coroutines.Continuation r39) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qi2.u0.D3(wq4.al2, int, long, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object E3(wq4.al2 r32, int r33, long r34, java.lang.String r36, java.lang.String r37, java.lang.String r38, kotlin.coroutines.Continuation r39) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qi2.u0.E3(wq4.al2, int, long, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        long longExtra = getIntent().getLongExtra("paid_collection_feed_id", 0L);
        if (longExtra != 0) {
            this.f337439d = ah0.v.t(longExtra);
        }
        this.f337444i = getIntent().getBooleanExtra("KEY_FINDER_SELF_FLAG", false);
        byte[] byteArrayExtra = getContext().getIntent().getByteArrayExtra("paid_collection_info");
        if (byteArrayExtra != null) {
            com.tencent.mm.protobuf.f from = new ag2().parseFrom(byteArrayExtra);
            kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderPaidCollectionInfo");
            this.f337442g = new m((ag2) from);
        }
        this.f337443h = getIntent().getBooleanExtra("paid_collection_drawer_mode", false);
        ((i50) ((oh5.n) ((w6) bv4.n0.c(w6.class)).G).getValue()).add(this.f337446n);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f337445m.clear();
        ((i50) ((oh5.n) ((w6) bv4.n0.c(w6.class)).G).getValue()).remove(this.f337446n);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f337439d = "";
        this.f337445m = new LinkedHashSet();
        this.f337446n = new m0(this);
    }
}
