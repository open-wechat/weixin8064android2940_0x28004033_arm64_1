package com.tencent.mm.modelvideo;

import android.content.Context;
import android.util.AttributeSet;
import aw0.g0;
import com.tencent.mm.pluginsdk.ui.tools.w3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import vj0.b;

/* loaded from: classes4.dex */
public class FullScreenMMVideoView extends MMVideoView {
    public String H1;

    public FullScreenMMVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private String getRootPath() {
        if (!x8.K0(this.H1)) {
            return this.H1;
        }
        return b.D() + "video/";
    }

    @Override // com.tencent.mm.pluginsdk.ui.AbstractVideoView
    public String N() {
        return this.f67533y0 + " ";
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView
    public void d0() {
        try {
            if (x8.K0(this.T)) {
                return;
            }
            this.f67533y0 = "MMVideo_FullScreen" + this.T.hashCode();
            String str = getRootPath() + "MMVideo_FullScreen_" + this.T.hashCode() + ".mp4";
            this.f67521l1 = str;
            w6.v(w6.s(str));
            m2.j("MicroMsg.FullScreenMMVideoView", "%s set video path [%s %s]", N(), this.f67533y0, this.f67521l1);
        } catch (Throwable th6) {
            m2.e("MicroMsg.FullScreenMMVideoView", th6.toString(), null);
        }
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.l1
    public void i(boolean z16, String str, int i16) {
        try {
            super.i(z16, str, i16);
            d0();
        } catch (Throwable th6) {
            m2.e("MicroMsg.FullScreenMMVideoView", th6.toString(), null);
        }
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView, com.tencent.mm.pluginsdk.ui.CommonVideoView, com.tencent.mm.pluginsdk.ui.AbstractVideoView, com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
        g0 g0Var;
        try {
            if (this.E1) {
                Y();
            } else {
                super.onCompletion();
                String str = this.f67533y0;
                if (str != null && (g0Var = this.f67531x0) != null) {
                    g0Var.d(str);
                }
                i0();
                w3 w3Var = this.f179449q;
                if (w3Var != null) {
                    w3Var.stop();
                }
            }
            this.f67526s1.release();
        } catch (Throwable th6) {
            m2.e("MicroMsg.FullScreenMMVideoView", th6.toString(), null);
        }
    }

    @Override // com.tencent.mm.modelvideo.MMVideoView
    public void setRootPath(String str) {
        this.H1 = str;
    }

    public FullScreenMMVideoView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
