package com.tencent.mm.plugin.multitalk.ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.multitalk.model.a0;
import com.tencent.mm.plugin.multitalk.model.a2;
import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.plugin.multitalk.mt_render.mt_render_impl.render.VideoView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.storage.d3;
import k83.b5;
import k83.c5;
import k83.d5;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oa.b;
import r53.i3;
import rd5.t0;
import rg0.j1;
import vs4.c;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\b\u0016B\u0017\u0012\u0006\u0010*\u001a\u00020)\u0012\u0006\u0010,\u001a\u00020+\u00a2\u0006\u0004\b-\u0010.J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005J\b\u0010\t\u001a\u0004\u0018\u00010\bR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0015\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010!\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001e\u0010\f\u001a\u0004\b\u001f\u0010\u000e\"\u0004\b \u0010\u0010R\"\u0010(\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'\u00a8\u0006/"}, d2 = {"Lcom/tencent/mm/plugin/multitalk/ui/widget/MultitalkFrameView;", "Lcom/tencent/mm/plugin/multitalk/model/a0;", "Landroid/widget/FrameLayout;", "Landroid/widget/ImageView;", "getAvatarIv", "", "getUsername", "getNickName", "Lk83/b5;", "getCurrentSnapShot", "", "h", "I", "getIndex", "()I", "setIndex", "(I)V", b.INDEX, "i", "getPosition", "setPosition", "position", "Lk83/c5;", "p", "Lk83/c5;", "getStatus", "()Lk83/c5;", "setStatus", "(Lk83/c5;)V", "status", "s", "getMId", "setMId", "mId", "w", "Lk83/b5;", "getElementPrev", "()Lk83/b5;", "setElementPrev", "(Lk83/b5;)V", "elementPrev", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-multitalk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class MultitalkFrameView extends FrameLayout implements a0 {

    /* renamed from: d */
    public final RelativeLayout f141529d;

    /* renamed from: e */
    public final VideoView f141530e;

    /* renamed from: f */
    public final TextView f141531f;

    /* renamed from: g */
    public final ImageView f141532g;

    /* renamed from: h, reason: from kotlin metadata */
    public int oa.b.INDEX java.lang.String;

    /* renamed from: i, reason: from kotlin metadata */
    public int position;

    /* renamed from: m */
    public String f141535m;

    /* renamed from: n */
    public String f141536n;

    /* renamed from: o */
    public final Paint f141537o;

    /* renamed from: p, reason: from kotlin metadata */
    public c5 status;

    /* renamed from: q */
    public final boolean f141539q;

    /* renamed from: r */
    public int f141540r;

    /* renamed from: s, reason: from kotlin metadata */
    public int mId;

    /* renamed from: t */
    public final boolean f141542t;

    /* renamed from: u */
    public int f141543u;

    /* renamed from: v */
    public int f141544v;

    /* renamed from: w, reason: from kotlin metadata */
    public b5 elementPrev;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultitalkFrameView(Context context, AttributeSet attr) {
        super(context, attr);
        o.g(context, "context");
        o.g(attr, "attr");
        this.f141535m = "";
        this.status = c5.f287329g;
        String str = z.f182616a;
        this.f141539q = c.a();
        this.mId = -1;
        this.f141542t = e3.sa().v();
        this.f141543u = getMeasuredWidth();
        this.f141544v = getMeasuredHeight();
        m2.o("MicroMsg.MultitalkFrameView", "MultitalkFrameView init " + hashCode(), new Object[0]);
        LayoutInflater.from(context).inflate(R.layout.c38, this);
        this.f141529d = (RelativeLayout) getRootView().findViewById(R.id.jwa);
        this.f141530e = (VideoView) getRootView().findViewById(R.id.ge1);
        this.f141532g = (ImageView) getRootView().findViewById(R.id.gdh);
        this.f141531f = (TextView) getRootView().findViewById(R.id.cr4);
        Paint paint = new Paint();
        this.f141537o = paint;
        paint.setColor(-16777216);
        paint.setFilterBitmap(false);
        paint.setTextSize(40.0f);
        this.elementPrev = new b5();
    }

    @Override // com.tencent.mm.plugin.multitalk.model.a0
    public void a(String userName, Bitmap bm6, int i16, int i17) {
        o.g(userName, "userName");
        o.g(bm6, "bm");
        ((t0) t0.f344539d).B(new d5(this, bm6, i16, i17));
    }

    @Override // com.tencent.mm.plugin.multitalk.model.a0
    public void b() {
        if (this.status == c5.f287326d) {
            ImageView imageView = this.f141532g;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            VideoView videoView = this.f141530e;
            if (videoView == null) {
                return;
            }
            videoView.setVisibility(8);
        }
    }

    public final void c() {
        a2 a2VarN;
        if (x8.K0(getF141535m())) {
            return;
        }
        m2.o("MicroMsg.MultitalkFrameView", "changeToAvatar %s from %s", getF141535m(), this.status.name());
        this.status = c5.f287326d;
        k();
        VideoView videoView = this.f141530e;
        if (videoView == null || (a2VarN = e3.sa().n()) == null) {
            return;
        }
        a2VarN.l(videoView, this.f141535m);
    }

    public final void d() {
        a2 a2VarN;
        m2.j("MicroMsg.MultitalkFrameView", "changeToNone %s from %s", getF141535m(), this.status.name());
        VideoView videoView = this.f141530e;
        if (videoView != null && (a2VarN = e3.sa().n()) != null) {
            a2VarN.l(videoView, this.f141535m);
        }
        this.status = c5.f287329g;
        g("", -1);
    }

    public final void e() {
        a2 a2VarN;
        this.status = c5.f287328f;
        this.elementPrev.f287316a = null;
        VideoView videoView = this.f141530e;
        if (videoView != null && (a2VarN = e3.sa().n()) != null) {
            a2VarN.a(videoView, this.f141535m);
        }
        ImageView imageView = this.f141532g;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        if (videoView == null) {
            return;
        }
        videoView.setVisibility(0);
    }

    public final void f() {
        a2 a2VarN;
        m2.o("MicroMsg.MultitalkFrameView", "changeToVideo %s from %s", getF141535m(), this.status.name());
        this.status = c5.f287327e;
        h(this.elementPrev);
        VideoView videoView = this.f141530e;
        if (videoView != null && (a2VarN = e3.sa().n()) != null) {
            a2VarN.a(videoView, this.f141535m);
        }
        ImageView imageView = this.f141532g;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        if (videoView == null) {
            return;
        }
        videoView.setVisibility(0);
    }

    public final void g(String username, int i16) {
        o.g(username, "username");
        m2.j("MicroMsg.MultitalkFrameView", "changeUser from %s to %s", this.f141535m, username);
        this.f141535m = username;
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(username, true);
        if (d3VarN != null) {
            this.f141536n = d3VarN.k2();
        } else {
            this.f141536n = username;
        }
        this.mId = i16;
        RelativeLayout relativeLayout = this.f141529d;
        if (relativeLayout != null) {
            relativeLayout.setTag(R.id.nwv, this.f141536n);
        }
    }

    @Override // com.tencent.mm.plugin.multitalk.model.a0
    /* renamed from: getAvatarIv, reason: from getter */
    public ImageView getF141532g() {
        return this.f141532g;
    }

    /* renamed from: getCurrentSnapShot, reason: from getter */
    public final b5 getElementPrev() {
        return this.elementPrev;
    }

    public final b5 getElementPrev() {
        return this.elementPrev;
    }

    /* renamed from: getIndex, reason: from getter */
    public final int getOa.b.INDEX java.lang.String() {
        return this.oa.b.INDEX java.lang.String;
    }

    public final int getMId() {
        return this.mId;
    }

    /* renamed from: getNickName, reason: from getter */
    public final String getF141536n() {
        return this.f141536n;
    }

    public final int getPosition() {
        return this.position;
    }

    public final c5 getStatus() {
        return this.status;
    }

    @Override // com.tencent.mm.plugin.multitalk.model.a0
    /* renamed from: getUsername, reason: from getter */
    public String getF141535m() {
        return this.f141535m;
    }

    public final void h(b5 b5Var) {
        if ((b5Var != null ? b5Var.f287316a : null) != null) {
            Bitmap bitmap = b5Var.f287316a;
            o.d(bitmap);
            if (bitmap.isRecycled()) {
                return;
            }
            String str = this.f141535m;
            if (str == null) {
                str = "";
            }
            Bitmap bitmap2 = b5Var.f287316a;
            o.d(bitmap2);
            a(str, bitmap2, 0, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Matrix i(int r6, int r7, int r8, int r9, int r10, int r11) {
        /*
            r5 = this;
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            int r1 = com.tencent.mm.plugin.voip.video.OpenGlRender.B
            r1 = 12
            r2 = 1073741824(0x40000000, float:2.0)
            if (r10 == r1) goto L2f
            r1 = 270(0x10e, float:3.78E-43)
            if (r10 != r1) goto L12
            goto L2f
        L12:
            r1 = 4
            if (r10 == r1) goto L19
            r1 = 90
            if (r10 != r1) goto L47
        L19:
            int r10 = -r8
            float r10 = (float) r10
            float r10 = r10 / r2
            int r1 = -r9
            float r1 = (float) r1
            float r1 = r1 / r2
            r0.postTranslate(r10, r1)
            r10 = 1119092736(0x42b40000, float:90.0)
            r0.postRotate(r10)
            float r10 = (float) r9
            float r10 = r10 / r2
            float r1 = (float) r8
            float r1 = r1 / r2
            r0.postTranslate(r10, r1)
            goto L44
        L2f:
            int r10 = -r8
            float r10 = (float) r10
            float r10 = r10 / r2
            int r1 = -r9
            float r1 = (float) r1
            float r1 = r1 / r2
            r0.postTranslate(r10, r1)
            r10 = 1132920832(0x43870000, float:270.0)
            r0.postRotate(r10)
            float r10 = (float) r9
            float r10 = r10 / r2
            float r1 = (float) r8
            float r1 = r1 / r2
            r0.postTranslate(r10, r1)
        L44:
            r4 = r9
            r9 = r8
            r8 = r4
        L47:
            r10 = 16
            r1 = 0
            if (r11 != r10) goto L57
            r10 = -1082130432(0xffffffffbf800000, float:-1.0)
            r11 = 1065353216(0x3f800000, float:1.0)
            r0.postScale(r10, r11)
            float r10 = (float) r8
            r0.postTranslate(r10, r1)
        L57:
            float r7 = (float) r7
            float r6 = (float) r6
            float r10 = r7 / r6
            float r9 = (float) r9
            float r8 = (float) r8
            float r11 = r9 / r8
            int r3 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r3 >= 0) goto L6e
            float r7 = r7 / r9
            r0.postScale(r7, r7)
            float r7 = r7 * r8
            float r6 = r6 - r7
            float r6 = r6 / r2
            r0.postTranslate(r6, r1)
            goto L82
        L6e:
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r10 <= 0) goto L7d
            float r6 = r6 / r8
            r0.postScale(r6, r6)
            float r6 = r6 * r9
            float r7 = r7 - r6
            float r7 = r7 / r2
            r0.postTranslate(r1, r7)
            goto L82
        L7d:
            float r6 = r6 / r8
            float r7 = r7 / r9
            r0.postScale(r6, r7)
        L82:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitalk.ui.widget.MultitalkFrameView.i(int, int, int, int, int, int):android.graphics.Matrix");
    }

    public final boolean j() {
        return this.status == c5.f287328f;
    }

    public final void k() {
        if (this.status == c5.f287326d) {
            e3.sa().q().getClass();
            ImageView f141532g = getF141532g();
            if (f141532g != null) {
                ((t0) t0.f344539d).B(new com.tencent.mm.plugin.multitalk.model.i3(f141532g, this));
            }
        }
    }

    public final void setElementPrev(b5 b5Var) {
        o.g(b5Var, "<set-?>");
        this.elementPrev = b5Var;
    }

    public final void setIndex(int i16) {
        this.oa.b.INDEX java.lang.String = i16;
    }

    public final void setMId(int i16) {
        this.mId = i16;
    }

    public final void setPosition(int i16) {
        this.position = i16;
    }

    public final void setStatus(c5 c5Var) {
        o.g(c5Var, "<set-?>");
        this.status = c5Var;
    }
}
