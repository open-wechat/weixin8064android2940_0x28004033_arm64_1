package j52;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.x7;
import wq4.nf1;

/* loaded from: classes.dex */
public final class k3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s3 f277066d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f277067e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f277068f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f277069g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ xd2.b f277070h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f277071i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f277072m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f277073n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ di5.l f277074o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(s3 s3Var, Context context, long j16, long j17, xd2.b bVar, boolean z16, boolean z17, boolean z18, di5.l lVar) {
        super(2);
        this.f277066d = s3Var;
        this.f277067e = context;
        this.f277068f = j16;
        this.f277069g = j17;
        this.f277070h = bVar;
        this.f277071i = z16;
        this.f277072m = z17;
        this.f277073n = z18;
        this.f277074o = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        di5.l lVar;
        int i16;
        Boolean boolValueOf;
        int i17;
        boolean z16;
        Context context;
        s3 s3Var;
        Integer num = (Integer) obj;
        String str = (String) obj2;
        di5.l lVar2 = this.f277074o;
        Context context2 = this.f277067e;
        s3 s3Var2 = this.f277066d;
        if (num != null && num.intValue() == 0) {
            Context context3 = this.f277067e;
            long j16 = this.f277068f;
            long j17 = this.f277069g;
            boolean z17 = this.f277071i;
            boolean z18 = this.f277072m;
            boolean z19 = this.f277073n;
            s3Var2.getClass();
            nf1 nf1Var = this.f277070h.f422630u;
            if (nf1Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderLivePersonalCente", "shouldShowAutoGenWidget:autoGenReplayOption is null, return false", null);
                lVar = lVar2;
                z16 = false;
            } else {
                com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("FINDER_LIVE_MMKV");
                if (r4VarH != null) {
                    lVar = lVar2;
                    i16 = 0;
                    boolValueOf = Boolean.valueOf(r4VarH.getBoolean("HAS_SHOW_AUTO_GEN_REPLAY_ID", false));
                } else {
                    lVar = lVar2;
                    i16 = 0;
                    boolValueOf = null;
                }
                if (nf1Var.getInteger(i16) == 1 && kotlin.jvm.internal.o.b(boolValueOf, Boolean.FALSE)) {
                    z16 = true;
                    i17 = 0;
                } else {
                    i17 = 0;
                    z16 = false;
                }
                nf1Var.getInteger(i17);
            }
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", "showSetAutoReplayGenWidget() called with: needDanmu=" + z17 + ", onlyMember=" + z18 + ", genHighlight=" + z19, null);
                context = context2;
                s3Var = s3Var2;
                s3Var.f277223i = new x7(context3, new r3(s3Var2, context3, j16, j17, z17, z18, z19));
                com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", "showSetAutoReplayGenWidget", null);
                x7 x7Var = s3Var.f277223i;
                if (x7Var != null) {
                    x7Var.u();
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", "shouldShowAutoGenWidget returned false, skipping widget display", null);
                context = context2;
                s3Var = s3Var2;
            }
            String string = s3Var.getContext().getResources().getString(R.string.nms);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            int i18 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.f198353c = string;
            b4Var.b(R.raw.check_mark_regular);
            b4Var.c();
            lVar.invoke(Boolean.TRUE);
        } else {
            if (str == null || str.length() == 0) {
                String string2 = s3Var2.getContext().getResources().getString(R.string.e6x);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                int i19 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                com.tencent.mm.ui.widget.dialog.b4 b4Var2 = new com.tencent.mm.ui.widget.dialog.b4(context2);
                b4Var2.f198353c = string2;
                b4Var2.c();
            } else {
                int i26 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                com.tencent.mm.ui.widget.dialog.b4 b4Var3 = new com.tencent.mm.ui.widget.dialog.b4(context2);
                b4Var3.f198353c = str;
                b4Var3.c();
            }
            lVar2.invoke(Boolean.FALSE);
        }
        return oh5.f0.f319900a;
    }
}
