package mi3;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.SnsChoosePostBussinessReportStruct;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.mmsight.segment.SliderSeekBar;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.plugin.cropvideo.EditVideoSeekBarView;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.g0;
import com.tencent.mm.ui.widget.dialog.i1;
import dz0.w6;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import ki3.r2;
import kk3.z0;
import kotlin.jvm.internal.c0;
import pp2.f5;
import tw4.e1;
import ui3.y;
import ui3.z;

/* loaded from: classes13.dex */
public final class l implements View.OnClickListener, com.tencent.mm.plugin.mmsight.segment.h, r2 {

    /* renamed from: d */
    public final ViewGroup f305530d;

    /* renamed from: e */
    public final z f305531e;

    /* renamed from: f */
    public final ImageView f305532f;

    /* renamed from: g */
    public final EditVideoSeekBarView f305533g;

    /* renamed from: h */
    public final ViewGroup f305534h;

    /* renamed from: i */
    public final ImageView f305535i;

    /* renamed from: m */
    public final ImageView f305536m;

    /* renamed from: n */
    public final TextView f305537n;

    /* renamed from: o */
    public fn0.b f305538o;

    /* renamed from: p */
    public RecordConfigProvider f305539p;

    /* renamed from: q */
    public g0 f305540q;

    /* renamed from: r */
    public g0 f305541r;

    /* renamed from: s */
    public boolean f305542s;

    /* renamed from: t */
    public float f305543t;

    /* renamed from: u */
    public float f305544u;

    /* renamed from: v */
    public String f305545v;

    /* renamed from: w */
    public boolean f305546w;

    /* renamed from: x */
    public boolean f305547x;

    /* renamed from: y */
    public boolean f305548y;

    /* renamed from: z */
    public int f305549z;

    public l(ViewGroup parent, z status) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        this.f305530d = parent;
        this.f305531e = status;
        View viewFindViewById = parent.findViewById(R.id.d81);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById;
        this.f305532f = imageView;
        View viewFindViewById2 = parent.findViewById(R.id.d80);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        EditVideoSeekBarView editVideoSeekBarView = (EditVideoSeekBarView) viewFindViewById2;
        this.f305533g = editVideoSeekBarView;
        this.f305534h = (ViewGroup) parent.findViewById(R.id.pqx);
        this.f305535i = (ImageView) parent.findViewById(R.id.hl5);
        this.f305536m = (ImageView) parent.findViewById(R.id.hoi);
        this.f305537n = (TextView) parent.findViewById(R.id.omg);
        this.f305544u = 1.0f;
        this.f305545v = "";
        imageView.setImageDrawable(gk.e(parent.getContext(), R.raw.icons_filled_crop, -1));
        imageView.setOnClickListener(this);
        editVideoSeekBarView.setCancelButtonClickListener(this);
        editVideoSeekBarView.setFinishButtonClickListener(this);
        ViewGroup.LayoutParams layoutParams = editVideoSeekBarView.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.bottomMargin += nk.c(parent.getContext());
        editVideoSeekBarView.setLayoutParams(layoutParams2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:120:0x002e, code lost:
    
        r8 = r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(boolean r17) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 831
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mi3.l.a(boolean):void");
    }

    public final String b(int i16) {
        ViewGroup viewGroup = this.f305530d;
        if (viewGroup.getContext() == null) {
            return "";
        }
        String string = viewGroup.getContext().getString(i16);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    public final void c(boolean z16) {
        String str = null;
        m2.j("MicroMsg.EditCropVideoPlugin", "[onClickFinder] fromBottomSheet:" + z16, null);
        yi3.j jVar = yi3.j.f437087a;
        jVar.m(3);
        jVar.j(3, 1L);
        Intent intent = new Intent();
        ((w6) ((f5) n0.c(f5.class))).Rb(4, 5, 44, intent);
        ((f5) n0.c(f5.class)).getClass();
        Context context = this.f305530d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        intent.putExtra("key_finder_sns_post_type", 3);
        intent.putExtra("key_finder_post_router", 6);
        intent.putExtra("key_finder_post_from", 6);
        intent.putExtra("key_finder_post_video_source", 1);
        intent.putExtra("key_form_sns", true);
        intent.putExtra("KEY_POST_DIRECTLY_FROM_SNS", true);
        fn0.b bVar = this.f305538o;
        if ((bVar != null ? bVar.f231923a : null) != null) {
            if (bVar != null) {
                str = bVar.f231923a;
            }
        } else if (bVar != null) {
            str = bVar.f231928f;
        }
        intent.putExtra("key_finder_post_sns_video_path", str);
        fn0.b bVar2 = this.f305538o;
        intent.putExtra("key_finder_post_sns_video_duration_ms", bVar2 != null ? bVar2.f231927e : 0);
        ((j0) n0.c(j0.class)).ae(context, intent);
    }

    public final void d() throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        kk3.c cVar = kk3.c.f290903a;
        ViewGroup viewGroup = this.f305530d;
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        boolean zB = cVar.b(context, "com.tencent.phoenix", "A24DC0755072F64C480DC06DCD3412BF");
        this.f305541r = e1.z(viewGroup.getContext(), b(zB ? R.string.ub : R.string.ua), "", b(R.string.x1), b(R.string.sg), new d(this, zB), new e(this));
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.h
    public void e(boolean z16, float f16, float f17) {
    }

    public final void f() {
        z0 z0Var = z0.f291018a;
        ViewGroup viewGroup = this.f305530d;
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        boolean zB = z0Var.b(context);
        yi3.h.f437076a.n("KEY_IS_CLICK_WESEE_BTN", 1);
        this.f305540q = e1.z(viewGroup.getContext(), b(zB ? R.string.us : R.string.uq), "", b(R.string.x1), b(R.string.sg), new f(this, zB), new g(zB, this));
    }

    public final void g() {
        ViewGroup viewGroup = this.f305534h;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        if (viewGroup != null) {
            viewGroup.setOnClickListener(this);
        }
        ViewGroup viewGroup2 = this.f305530d;
        ImageView imageView = this.f305535i;
        if (imageView != null) {
            imageView.setImageDrawable(gk.e(viewGroup2.getContext(), R.raw.icons_filled_wesee, -1));
        }
        ImageView imageView2 = this.f305536m;
        if (imageView2 != null) {
            imageView2.setImageDrawable(gk.e(viewGroup2.getContext(), R.raw.icons_filled_arrow, -1));
        }
        if (oj.u(viewGroup != null ? viewGroup.getContext() : null, false)) {
            ViewGroup.LayoutParams layoutParams = viewGroup != null ? viewGroup.getLayoutParams() : null;
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin += oj.p(viewGroup != null ? viewGroup.getContext() : null);
            if (viewGroup == null) {
                return;
            }
            viewGroup.setLayoutParams(marginLayoutParams);
        }
    }

    public final void h(float f16, float f17) {
        fn0.b bVar = this.f305538o;
        if (bVar != null) {
            float f18 = bVar.f231927e - bVar.f231926d;
            float f19 = (f17 - f16) * f18;
            RecordConfigProvider recordConfigProvider = this.f305539p;
            kotlin.jvm.internal.o.d(recordConfigProvider);
            int i16 = recordConfigProvider.f146471w + 250;
            fn0.b bVar2 = this.f305538o;
            kotlin.jvm.internal.o.d(bVar2);
            int i17 = bVar2.f231927e;
            if (i16 > i17) {
                i16 = i17;
            }
            float f26 = f19 - i16;
            if (f26 < 0.0f) {
                f26 = 0.0f;
            }
            int i18 = ((int) f26) / 2;
            int iRound = Math.round(f16 * f18) + i18;
            int iRound2 = Math.round(f18 * f17) - i18;
            Bundle bundle = new Bundle();
            bundle.putInt("EDIT_CROP_VIDEO_LENGTH_START_TIME_INT", iRound);
            bundle.putInt("EDIT_CROP_VIDEO_LENGTH_END_TIME_INT", iRound2);
            this.f305531e.l(y.f373261y0, bundle);
        }
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.h
    public void k(boolean z16, float f16, float f17) {
        this.f305533g.announceForAccessibility(is4.a.r(this.f305530d.getContext(), z16 ? R.string.gw : R.string.gx));
        z.p(this.f305531e, y.f373233p1, null, 2, null);
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.h
    public void n(boolean z16, float f16, float f17) {
        this.f305543t = f16;
        this.f305544u = f17;
        h(f16, f17);
        fn0.b bVar = this.f305538o;
        if (bVar != null) {
            int i16 = bVar.f231927e - bVar.f231926d;
            Object[] objArr = new Object[1];
            objArr[0] = Float.valueOf(z16 ? (f16 * i16) / 1000 : (f17 * i16) / 1000);
            String str = String.format("%.2f", Arrays.copyOf(objArr, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            String strR = is4.a.r(this.f305530d.getContext(), R.string.h4);
            kotlin.jvm.internal.o.f(strR, "getString(...)");
            String str2 = String.format(strR, Arrays.copyOf(new Object[]{str}, 1));
            kotlin.jvm.internal.o.f(str2, "format(...)");
            this.f305533g.announceForAccessibility(str2);
        }
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        ViewGroup viewGroup = this.f305534h;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        EditVideoSeekBarView editVideoSeekBarView = this.f305533g;
        if (editVideoSeekBarView.getVisibility() != 0) {
            return false;
        }
        z.p(this.f305531e, y.f373239r1, null, 2, null);
        editVideoSeekBarView.animate().alpha(0.0f).setDuration(100L).setListener(new a(this));
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException, PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/cropvideo/EditCropVideoPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        ViewGroup viewGroup = this.f305534h;
        z zVar = this.f305531e;
        EditVideoSeekBarView editVideoSeekBarView = this.f305533g;
        if (numValueOf != null && numValueOf.intValue() == R.id.d6s) {
            SliderSeekBar sliderSeekBar = editVideoSeekBarView.recyclerThumbSeekBar.f140078p;
            if (sliderSeekBar != null) {
                sliderSeekBar.d();
            }
            z.p(zVar, y.f373239r1, null, 2, null);
            editVideoSeekBarView.animate().alpha(0.0f).setDuration(100L).setListener(new b(this));
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
        } else if (numValueOf != null && numValueOf.intValue() == R.id.d6w) {
            h(this.f305543t, this.f305544u);
            z.p(zVar, y.f373242s1, null, 2, null);
            if (!this.f305542s) {
                editVideoSeekBarView.animate().alpha(0.0f).setDuration(100L).setListener(new c(this));
            }
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            fn0.b bVar = this.f305538o;
            if (bVar != null) {
                float f16 = bVar.f231927e - bVar.f231926d;
                yi3.h.f437076a.n("KEY_VIDEO_CROP_DURATION_MS_INT", Integer.valueOf((int) ((this.f305544u - this.f305543t) * f16)));
                yi3.j jVar = yi3.j.f437087a;
                long j16 = (long) (this.f305543t * f16);
                m2.j("MicroMsg.VideoWidgetReporter", "setCropVideoStartTime >> " + j16, null);
                yi3.j.f437088b.N = j16;
                long j17 = (long) (f16 * this.f305544u);
                m2.j("MicroMsg.VideoWidgetReporter", "setCropVideoEndTime >> " + j17, null);
                yi3.j.f437088b.O = j17;
            }
        } else if (numValueOf != null && numValueOf.intValue() == R.id.d81) {
            a(false);
            yi3.h.c(yi3.h.f437076a, "KEY_CLICK_VIDEO_CROP_COUNT_INT", 0, 2, null);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.pqx) {
            if (!i9.MomentChannels.k(view.getContext(), null)) {
                ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/cropvideo/EditCropVideoPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            if (this.f305549z >= 2) {
                yi3.h hVar = yi3.h.f437076a;
                SnsChoosePostBussinessReportStruct snsChoosePostBussinessReportStruct = new SnsChoosePostBussinessReportStruct();
                snsChoosePostBussinessReportStruct.f57553e = 1L;
                snsChoosePostBussinessReportStruct.f57552d = snsChoosePostBussinessReportStruct.b("sessionid", yi3.h.f437085j, true);
                snsChoosePostBussinessReportStruct.k();
                c0 c0Var = new c0();
                c0Var.f292771d = true;
                i1 i1Var = new i1(this.f305530d.getContext(), 1, true);
                i1Var.f198461i = new h(i1Var, this);
                i1Var.f198469q = new i(c0Var, this, i1Var);
                i1Var.f198453d = new j(c0Var);
                i1Var.u();
            } else if (this.f305546w) {
                c(false);
                yi3.h.f437076a.j(1L);
            } else if (this.f305547x) {
                f();
            } else if (this.f305548y) {
                d();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/cropvideo/EditCropVideoPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void release() {
        this.f305533g.b();
        g0 g0Var = this.f305540q;
        if (g0Var != null) {
            kotlin.jvm.internal.o.e(g0Var, "null cannot be cast to non-null type android.app.Dialog");
            if (g0Var.isShowing()) {
                g0 g0Var2 = this.f305540q;
                if (g0Var2 != null) {
                    g0Var2.dismiss();
                }
                m2.j("MicroMsg.EditCropVideoPlugin", "release dismiss dialog", null);
            }
        }
    }

    @Override // ki3.r2
    public void reset() {
        this.f305545v = "";
        this.f305533g.b();
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        this.f305532f.setVisibility(i16);
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.h
    public void t(float f16, float f17) {
        this.f305543t = f16;
        this.f305544u = f17;
        h(f16, f17);
    }
}
