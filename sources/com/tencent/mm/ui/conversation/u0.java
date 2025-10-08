package com.tencent.mm.ui.conversation;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.NoMeasuredTextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes7.dex */
public class u0 extends o2 {

    /* renamed from: J, reason: collision with root package name */
    public final HashMap f195233J;
    public final List K;

    public u0(Context context, String str, com.tencent.mm.ui.q9 q9Var) {
        super(context, q9Var);
        new Paint();
        this.f195233J = new HashMap();
        this.K = new ArrayList();
    }

    @Override // com.tencent.mm.ui.conversation.o2
    public String B() {
        return ".conbox";
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        s(((com.tencent.mm.storage.q3) nt0.n8.b().s()).s(1, null, "conversationboxservice", -1));
        com.tencent.mm.ui.q9 q9Var = this.f196428h;
        if (q9Var != null) {
            q9Var.b(null);
        }
        notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.conversation.o2
    public void v(String str, n2 n2Var) throws Resources.NotFoundException {
        int dimensionPixelOffset;
        float fMeasureText;
        float f16;
        float fMin;
        CharSequence charSequence;
        HashMap map = this.f195233J;
        String strC = (String) map.get(str);
        if (TextUtils.isEmpty(strC)) {
            strC = qw4.c0.c(qw4.c0.b(str));
            if (!TextUtils.isEmpty(strC)) {
                map.put(str, strC);
            }
        }
        if (TextUtils.isEmpty(strC)) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) n2Var.f194986c.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.weight = 0.0f;
            n2Var.f194986c.setLayoutParams(layoutParams);
        } else {
            n2Var.f194987d.setVisibility(0);
            n2Var.f194987d.setText(this.f196425e.getString(R.string.f46271r2, strC));
            int i16 = this.f196425e.getResources().getDisplayMetrics() != null ? this.f196425e.getResources().getDisplayMetrics().widthPixels : 0;
            int dimensionPixelOffset2 = n2Var.f194988e.getLayoutParams().width;
            if (is4.a.D(this.f196425e)) {
                dimensionPixelOffset = this.f196425e.getResources().getDimensionPixelOffset(R.dimen.f36702i4);
                if (dimensionPixelOffset2 < 0) {
                    dimensionPixelOffset2 = this.f196425e.getResources().getDimensionPixelOffset(R.dimen.f36433at);
                }
            } else {
                dimensionPixelOffset = this.f196425e.getResources().getDimensionPixelOffset(R.dimen.f36703i5);
                if (dimensionPixelOffset2 < 0) {
                    dimensionPixelOffset2 = this.f196425e.getResources().getDimensionPixelOffset(R.dimen.f36434au);
                }
            }
            int dimensionPixelOffset3 = this.f196425e.getResources().getDimensionPixelOffset(R.dimen.f36677hf) * 2;
            int dimensionPixelOffset4 = this.f196425e.getResources().getDimensionPixelOffset(R.dimen.f36677hf);
            l2 l2Var = (l2) this.f195021p.get(str);
            String string = (l2Var == null || (charSequence = l2Var.f194925a) == null) ? "" : charSequence.toString();
            NoMeasuredTextView noMeasuredTextView = n2Var.f194986c;
            float fMeasureText2 = ((noMeasuredTextView == null || string == null) ? 0.0f : noMeasuredTextView.getPaint().measureText(string)) + 48.0f;
            NoMeasuredTextView noMeasuredTextView2 = n2Var.f194986c;
            if (noMeasuredTextView2 == null || com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                fMeasureText = 0.0f;
            } else {
                String str2 = string.substring(0, string.offsetByCodePoints(0, 1)) + "\u2026";
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationAdapter", "getMinTextWidth, minText: " + str2, null);
                fMeasureText = noMeasuredTextView2.getPaint().measureText(str2);
            }
            float fMin2 = (int) Math.min(fMeasureText2, fMeasureText + 48.0f);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationAdapter", "nickNameMinWidth:%f", Float.valueOf(fMin2));
            int dimensionPixelOffset5 = this.f196425e.getResources().getDimensionPixelOffset(R.dimen.f36434au);
            int dimensionPixelOffset6 = this.f196425e.getResources().getDimensionPixelOffset(R.dimen.f36688hq);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationAdapter", "screenWidth:%d, avatarLayoutWidth:%d, timeTVWidth:%d", Integer.valueOf(i16), Integer.valueOf(dimensionPixelOffset), Integer.valueOf(dimensionPixelOffset2));
            float f17 = i16 > 0 ? ((((i16 - dimensionPixelOffset) - dimensionPixelOffset3) - dimensionPixelOffset2) - dimensionPixelOffset4) - dimensionPixelOffset6 : 0.0f;
            if (fMeasureText2 <= f17 && fMeasureText2 < f17 && f17 > 0.0f) {
                fMin = Math.min(fMeasureText2 / f17, (f17 - dimensionPixelOffset5) / f17);
                f16 = 1.0f - fMin;
            } else {
                f16 = 0.4f;
                fMin = 0.6f;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationAdapter", "nickNameParentRemainWidth: %f, nicknameTVWeight:%f, sourceTVWeight:%f", Float.valueOf(f17), Float.valueOf(fMin), Float.valueOf(f16));
            if (f17 > 0.0f) {
                float fMin3 = Math.min(1.0f, fMin2 / f17);
                if (fMin3 > fMin) {
                    f16 = 1.0f - fMin3;
                    fMin = fMin3;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationAdapter", "weight fixed, nicknameTVWeight:%f, sourceTVWeight:%f", Float.valueOf(fMin), Float.valueOf(f16));
            if (vs4.c.a()) {
                n2Var.f194986c.post(new t0(this, n2Var, (int) (dimensionPixelOffset6 + f17), (int) (f17 * fMin)));
            }
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) n2Var.f194986c.getLayoutParams();
            layoutParams2.width = 0;
            layoutParams2.weight = fMin;
            n2Var.f194986c.setLayoutParams(layoutParams2);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) n2Var.f194987d.getLayoutParams();
            layoutParams3.width = 0;
            layoutParams3.weight = f16;
            n2Var.f194987d.setLayoutParams(layoutParams3);
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma(n2Var.f194985b, str, 0.1f);
        ArrayList arrayList = (ArrayList) this.K;
        if (arrayList.contains(str)) {
            return;
        }
        arrayList.add(str);
    }

    @Override // com.tencent.mm.ui.conversation.o2
    public void y(l2 l2Var, com.tencent.mm.storage.p3 p3Var, n2 n2Var, View view) {
    }
}
