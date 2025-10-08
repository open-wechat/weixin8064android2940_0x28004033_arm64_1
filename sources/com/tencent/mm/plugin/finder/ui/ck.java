package com.tencent.mm.plugin.finder.ui;

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.Date;
import java.util.List;

/* loaded from: classes10.dex */
public final class ck {

    /* renamed from: a, reason: collision with root package name */
    public final FinderAlbumUI f121323a;

    /* renamed from: b, reason: collision with root package name */
    public final ViewGroup f121324b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f121325c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f121326d;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ck(com.tencent.mm.plugin.finder.ui.FinderAlbumUI r13, android.view.ViewGroup r14) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.ck.<init>(com.tencent.mm.plugin.finder.ui.FinderAlbumUI, android.view.ViewGroup):void");
    }

    public static final void a(ck ckVar, boolean z16) {
        ViewGroup viewGroup = ckVar.f121324b;
        ((LinearLayout) viewGroup.findViewById(R.id.f43435o10)).setVisibility(z16 ? 0 : 8);
        ((TextView) viewGroup.findViewById(R.id.f43436o11)).setText(R.string.fi6);
        TextView textView = (TextView) viewGroup.findViewById(R.id.o1e);
        textView.setVisibility(z16 ? 0 : 8);
        textView.setOnClickListener(new yj(ckVar));
    }

    public static final void b(ck ckVar) {
        ckVar.getClass();
        ((ps0.i) ((fs0.g) bv4.n0.c(fs0.g.class))).getClass();
        gs0.g gVar = gs0.g.f255585a;
        Context context = ckVar.f121324b.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        gVar.c("scene_finder_v2", context, new zj(ckVar), new ak(ckVar));
    }

    public final Shader c() {
        TextView textView = this.f121325c;
        return new LinearGradient(0.0f, 0.0f, textView.getPaint().measureText(textView.getText().toString()), 2 * textView.getTextSize(), new int[]{-17032, -39322}, new float[]{0.2052f, 0.6732f}, Shader.TileMode.CLAMP);
    }

    public final void d(int i16) {
        ViewGroup viewGroup;
        int i17 = 0;
        boolean z16 = i16 > 0;
        TextView textView = this.f121325c;
        if (textView.isEnabled() == z16) {
            return;
        }
        textView.setEnabled(z16);
        if (this.f121326d) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            kotlin.jvm.internal.o.f(compoundDrawables, "getCompoundDrawables(...)");
            int length = compoundDrawables.length;
            while (true) {
                viewGroup = this.f121324b;
                if (i17 >= length) {
                    break;
                }
                Drawable drawable = compoundDrawables[i17];
                if (drawable != null) {
                    if (z16) {
                        y3.b.h(drawable, null);
                    } else {
                        y3.b.g(drawable, is4.a.d(viewGroup.getContext(), R.color.BW_100_Alpha_0_2));
                    }
                }
                i17++;
            }
            if (z16) {
                textView.getPaint().setShader(c());
                textView.setTextColor(-1);
            } else {
                textView.getPaint().setShader(null);
                textView.setTextColor(is4.a.d(viewGroup.getContext(), R.color.BW_100_Alpha_0_2));
            }
        }
    }

    public final Date e(String str) {
        boolean z16;
        if (str != null) {
            try {
                z16 = str.length() == 0;
            } catch (Exception unused) {
                return null;
            }
        }
        if (z16) {
            return null;
        }
        List listB0 = wk5.n0.b0(str, new String[]{"/"}, false, 0, 6, null);
        if (listB0.size() != 3) {
            return null;
        }
        return new Date(Integer.parseInt((String) listB0.get(0)) - 1900, Integer.parseInt((String) listB0.get(1)) - 1, Integer.parseInt((String) listB0.get(2)));
    }
}
