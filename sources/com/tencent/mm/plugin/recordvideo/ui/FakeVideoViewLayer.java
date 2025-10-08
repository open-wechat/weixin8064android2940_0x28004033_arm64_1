package com.tencent.mm.plugin.recordvideo.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import cj3.b;
import cj3.c;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.thumbplayer.api.ITPPlayer;
import gk3.a;
import gk3.g;
import gl.ib;
import java.util.LinkedList;
import kj3.e;
import kk3.d0;
import kk3.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wq4.fd;
import wq4.te0;
import xh3.i;
import xh3.j;
import xh3.k;
import xh3.l;
import xh3.m;
import xh3.n;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016\u00a8\u0006\r"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/FakeVideoViewLayer;", "Landroid/widget/RelativeLayout;", "Lcj3/c;", "Lgl/ib;", "videoEditData", "Loh5/f0;", "setFakeVideoInfo", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class FakeVideoViewLayer extends RelativeLayout implements c {

    /* renamed from: s */
    public static final /* synthetic */ int f146647s = 0;

    /* renamed from: d */
    public final String f146648d;

    /* renamed from: e */
    public te0 f146649e;

    /* renamed from: f */
    public ITPPlayer f146650f;

    /* renamed from: g */
    public AudioCacheInfo f146651g;

    /* renamed from: h */
    public boolean f146652h;

    /* renamed from: i */
    public ImageView f146653i;

    /* renamed from: m */
    public g f146654m;

    /* renamed from: n */
    public boolean f146655n;

    /* renamed from: o */
    public boolean f146656o;

    /* renamed from: p */
    public int f146657p;

    /* renamed from: q */
    public int f146658q;

    /* renamed from: r */
    public int f146659r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FakeVideoViewLayer(Context context) {
        super(context);
        o.g(context, "context");
        this.f146648d = "MicroMsg.FakeVideoViewLayer";
    }

    public final void a(g gVar) {
        boolean z16 = this.f146655n;
        String str = this.f146648d;
        if (!z16) {
            m2.j(str, "requestLoopFakeFrame stop", null);
            return;
        }
        if (!o.b(gVar, this.f146654m)) {
            m2.j(str, "requestLoopFakeFrame frameRetriever not match", null);
            return;
        }
        te0 te0Var = this.f146649e;
        if ((te0Var != null && te0Var.f410716y) || !this.f146656o) {
            m2.j(str, "requestLoopFakeFrame local capture video or not useFakeImage", null);
            return;
        }
        a aVarA = gVar.a();
        ImageView imageView = this.f146653i;
        if (imageView != null) {
            imageView.setImageBitmap(aVarA != null ? aVarA.f247901a : null);
        }
        ImageView imageView2 = this.f146653i;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        if (aVarA != null) {
            Long lValueOf = Long.valueOf(aVarA.f247902b);
            long jLongValue = lValueOf.longValue();
            Long l16 = ((1L > jLongValue ? 1 : (1L == jLongValue ? 0 : -1)) <= 0 && (jLongValue > 1001L ? 1 : (jLongValue == 1001L ? 0 : -1)) < 0) && this.f146655n && o.b(gVar, this.f146654m) ? lValueOf : null;
            if (l16 != null) {
                long jLongValue2 = l16.longValue();
                ImageView imageView3 = this.f146653i;
                if (imageView3 != null) {
                    imageView3.postDelayed(new b(this, gVar), jLongValue2);
                }
            }
        }
    }

    @Override // cj3.c
    public void setFakeVideoInfo(ib videoEditData) {
        String str;
        d0 d0VarA;
        o.g(videoEditData, "videoEditData");
        te0 te0Var = new te0();
        byte[] bArr = videoEditData.field_baseItemData;
        if (bArr == null) {
            te0Var = null;
        } else {
            try {
                te0Var.parseFrom(bArr);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        if (te0Var == null) {
            return;
        }
        this.f146657p = videoEditData.field_targetWidth;
        this.f146658q = videoEditData.field_targetHeight;
        this.f146659r = videoEditData.field_videoRotate;
        String str2 = "LogStory: setFakeVideoInfo " + te0Var.f410714w;
        String str3 = this.f146648d;
        m2.j(str3, str2, null);
        this.f146649e = te0Var;
        if (this.f146653i == null) {
            ImageView imageView = new ImageView(getContext());
            int i16 = this.f146659r;
            if (i16 == 90 || i16 == 270) {
                int i17 = this.f146658q;
                this.f146658q = this.f146657p;
                this.f146657p = i17;
            }
            if (this.f146657p > this.f146658q) {
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            } else {
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
            this.f146653i = imageView;
        }
        removeAllViews();
        te0 te0Var2 = this.f146649e;
        boolean z16 = (te0Var2 == null || (str = te0Var2.f410698d) == null || (d0VarA = e0.f290924a.a(str)) == null) ? false : d0VarA.f290918g;
        boolean z17 = true;
        this.f146656o = (te0Var.f410716y || z16) ? false : true;
        m2.j(str3, "useFakeImage:" + this.f146656o + ", isCaptureVideo:" + te0Var.f410716y + ", matchScreenRatio:" + z16, null);
        if (this.f146656o) {
            addView(this.f146653i, new RelativeLayout.LayoutParams(-1, -1));
            ImageView imageView2 = this.f146653i;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
        } else {
            n nVar = n.f423880a;
            Context context = getContext();
            o.f(context, "getContext(...)");
            m2.j("MicroMsg.mix_background.VideoEditStorageUtil", "reshow the fake story which has editor item", null);
            LinkedList<fd> baseItemData = te0Var.f410713v;
            o.f(baseItemData, "baseItemData");
            for (fd fdVar : baseItemData) {
                int i18 = fdVar.f398978d;
                e eVar = e.f290623e;
                if (i18 == 1) {
                    x3.h(new i(context, this, fdVar));
                } else if (i18 == 2) {
                    x3.h(new j(context, this, fdVar));
                } else if (i18 == 3) {
                    x3.h(new k(context, this, fdVar));
                } else if (i18 == 4) {
                    x3.h(new l(context, this, fdVar));
                } else if (i18 == 5) {
                    x3.h(new m(te0Var, fdVar, context, this));
                }
            }
            ImageView imageView3 = this.f146653i;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
        }
        if (te0Var.f410704m != null) {
            AudioCacheInfo audioCacheInfo = new AudioCacheInfo();
            audioCacheInfo.f146496e = te0Var.f410705n;
            audioCacheInfo.f146501m = te0Var.f410707p;
            audioCacheInfo.f146500i = te0Var.f410704m;
            audioCacheInfo.f146497f = te0Var.f410706o;
            this.f146651g = audioCacheInfo;
        } else {
            this.f146651g = null;
        }
        int i19 = te0Var.f410702h;
        if (i19 != 0 && i19 != 2) {
            z17 = false;
        }
        this.f146652h = z17;
        this.f146655n = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FakeVideoViewLayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f146648d = "MicroMsg.FakeVideoViewLayer";
    }
}
