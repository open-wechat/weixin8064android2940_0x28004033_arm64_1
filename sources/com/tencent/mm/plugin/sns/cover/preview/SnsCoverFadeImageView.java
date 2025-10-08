package com.tencent.mm.plugin.sns.cover.preview;

import ah0.v;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import bv4.n0;
import com.tencent.mm.plugin.sns.storage.v1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import iw3.i;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nw3.h;
import nw3.l;
import oa.b;
import ow3.a;
import r90.j4;
import r90.k4;
import wk5.i0;
import wu0.f;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\b\u0012\u0010\u0013J\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002J\u001c\u0010\u0007\u001a\u00020\u00042\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002J\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u0010\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\bJ\u0010\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/plugin/sns/cover/preview/SnsCoverFadeImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Lkotlin/Function1;", "Landroid/graphics/Bitmap;", "Loh5/f0;", "getSourceDecodeCallback", "callback", "setSourceDecodeCallback", "Liw3/i;", "getSnsCoverReporter", "reporter", "setSnsCoverReporter", b.SOURCE, "setImageBitmapWithFade", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "sns-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class SnsCoverFadeImageView extends AppCompatImageView {

    /* renamed from: g */
    public static final /* synthetic */ int f154205g = 0;

    /* renamed from: f */
    public final j4 f154206f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnsCoverFadeImageView(Context context, AttributeSet attributeSet) {
        l lVar;
        super(context, attributeSet);
        o.g(context, "context");
        setScaleType(ImageView.ScaleType.CENTER_CROP);
        if (((k4) n0.c(k4.class)) != null) {
            SnsMethodCalculate.markStartTimeMs("createSnsCoverFadeDelegate", "com.tencent.mm.feature.sns.SnsCoverFadeImageService");
            lVar = new l(this);
            SnsMethodCalculate.markEndTimeMs("createSnsCoverFadeDelegate", "com.tencent.mm.feature.sns.SnsCoverFadeImageService");
        } else {
            lVar = null;
        }
        this.f154206f = lVar;
    }

    public final i getSnsCoverReporter() {
        j4 j4Var = this.f154206f;
        if (j4Var == null) {
            return null;
        }
        SnsMethodCalculate.markStartTimeMs("getSnsCoverReporter", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate");
        i iVar = ((l) j4Var).f314899c;
        SnsMethodCalculate.markEndTimeMs("getSnsCoverReporter", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate");
        return iVar;
    }

    public final di5.l getSourceDecodeCallback() {
        j4 j4Var = this.f154206f;
        if (j4Var == null) {
            return null;
        }
        SnsMethodCalculate.markStartTimeMs("getSourceDecodeCallback", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate");
        di5.l lVar = ((l) j4Var).f314898b;
        SnsMethodCalculate.markEndTimeMs("getSourceDecodeCallback", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate");
        return lVar;
    }

    public final void p(String userName, long j16, String str, boolean z16) {
        o.g(userName, "userName");
        j4 j4Var = this.f154206f;
        if (j4Var != null) {
            l lVar = (l) j4Var;
            SnsMethodCalculate.markStartTimeMs("setImagePath", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate");
            m2.j("MicroMsg.SnsCoverFadeImageView", "SnsCoverFadeImageView load cover,imagePath:" + str, null);
            if (str != null && i0.w(str, "http", false)) {
                SnsMethodCalculate.markStartTimeMs("getSnsCoverReporter", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate");
                i iVar = lVar.f314899c;
                SnsMethodCalculate.markEndTimeMs("getSnsCoverReporter", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate");
                if (iVar != null) {
                    ((a) iVar).g(false);
                }
                String strA = v1.f156413g.a(userName);
                vu0.a aVarB = vu0.a.b();
                f fVar = new f();
                fVar.f417285f = strA;
                fVar.f417281b = true;
                aVarB.d(str, fVar.a(), new nw3.i(userName, j16, strA, lVar, z16, str));
            } else {
                SnsMethodCalculate.markStartTimeMs("getSnsCoverReporter", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate");
                i iVar2 = lVar.f314899c;
                SnsMethodCalculate.markEndTimeMs("getSnsCoverReporter", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate");
                if (iVar2 != null) {
                    ((a) iVar2).g(true);
                }
                lVar.c(str, z16);
            }
            SnsMethodCalculate.markEndTimeMs("setImagePath", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate");
        }
    }

    public final void setImageBitmapWithFade(Bitmap bitmap) {
        j4 j4Var = this.f154206f;
        if (j4Var != null) {
            l lVar = (l) j4Var;
            SnsMethodCalculate.markStartTimeMs("setImageBitmapWithFade", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate");
            if (bitmap == null) {
                SnsMethodCalculate.markEndTimeMs("setImageBitmapWithFade", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate");
                return;
            }
            if ((bitmap.getHeight() * 1.0f) / bitmap.getWidth() < 1.7777778f) {
                lVar.a(bitmap, bitmap.getWidth(), (int) (bitmap.getWidth() * 1.7777778f));
            } else {
                v.V(new h(lVar, bitmap));
            }
            SnsMethodCalculate.markEndTimeMs("setImageBitmapWithFade", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate");
        }
    }

    public final void setSnsCoverReporter(i iVar) {
        j4 j4Var = this.f154206f;
        if (j4Var == null) {
            return;
        }
        SnsMethodCalculate.markStartTimeMs("setSnsCoverReporter", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate");
        ((l) j4Var).f314899c = iVar;
        SnsMethodCalculate.markEndTimeMs("setSnsCoverReporter", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate");
    }

    public final void setSourceDecodeCallback(di5.l lVar) {
        j4 j4Var = this.f154206f;
        if (j4Var == null) {
            return;
        }
        SnsMethodCalculate.markStartTimeMs("setSourceDecodeCallback", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate");
        ((l) j4Var).f314898b = lVar;
        SnsMethodCalculate.markEndTimeMs("setSourceDecodeCallback", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate");
    }
}
