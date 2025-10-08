package jv1;

import android.graphics.Color;
import com.tencent.mm.plugin.emojicapture.ui.preview.StickerPreviewView;
import cv1.n;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import wk5.i0;
import wk5.n0;

/* loaded from: classes10.dex */
public final class k extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ou4.j f284344d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ StickerPreviewView f284345e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ou4.j jVar, StickerPreviewView stickerPreviewView) {
        super(0);
        this.f284344d = jVar;
        this.f284345e = stickerPreviewView;
    }

    @Override // di5.a
    public Object invoke() {
        int color;
        int iA;
        ou4.j jVar = this.f284344d;
        String str = jVar != null ? jVar.f322571d : null;
        boolean z16 = true;
        int i16 = 0;
        boolean z17 = str == null || str.length() == 0;
        StickerPreviewView stickerPreviewView = this.f284345e;
        if (z17) {
            stickerPreviewView.C.c(null, -16777216, n.a(-16777216));
        } else {
            String stringColor = jVar != null ? jVar.f322572e : null;
            String stringColor2 = jVar != null ? jVar.f322573f : null;
            if (stringColor == null || n0.K(stringColor)) {
                color = -1;
            } else {
                o.g(stringColor, "stringColor");
                if (i0.w(stringColor, "#", false)) {
                    color = Color.parseColor(stringColor);
                } else {
                    try {
                        wk5.a.a(16);
                        color = (Integer.parseInt(stringColor, 16) & (-1)) | (-16777216);
                    } catch (Exception unused) {
                        color = 0;
                    }
                }
            }
            if (stringColor2 != null && !n0.K(stringColor2)) {
                z16 = false;
            }
            if (z16) {
                iA = n.a(color);
            } else {
                o.g(stringColor2, "stringColor");
                if (i0.w(stringColor2, "#", false)) {
                    iA = Color.parseColor(stringColor2);
                } else {
                    try {
                        wk5.a.a(16);
                        i16 = (Integer.parseInt(stringColor2, 16) & (-1)) | (-16777216);
                    } catch (Exception unused2) {
                    }
                    iA = i16;
                }
            }
            stickerPreviewView.C.c(jVar != null ? jVar.f322571d : null, color, iA);
        }
        stickerPreviewView.B.setStickerPack(jVar);
        return f0.f319900a;
    }
}
