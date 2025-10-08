package com.tencent.mm.plugin.webview.ui.tools;

import android.graphics.Paint;
import android.os.Bundle;
import android.text.Spannable;
import android.text.TextPaint;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/SDKOAuthWechatUI;", "Lcom/tencent/mm/plugin/mvvmbase/BaseMvvmActivity;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class SDKOAuthWechatUI extends BaseMvvmActivity {

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f173684o = 0;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f173685e = oh5.h.a(new e3(this));

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f173686f = oh5.h.a(new c3(this));

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f173687g = oh5.h.a(new d3(this));

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f173688h = oh5.h.a(new v2(this));

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f173689i = oh5.h.a(new w2(this));

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f173690m = oh5.h.a(new x2(this));

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f173691n = oh5.h.a(new y2(this));

    public static final void M6(SDKOAuthWechatUI sDKOAuthWechatUI, ConstraintLayout.LayoutParams layoutParams) {
        int iB = is4.a.b(sDKOAuthWechatUI.getContext(), 6);
        float fQ = is4.a.q(sDKOAuthWechatUI.getContext());
        int i16 = (int) (iB * fQ);
        ((ViewGroup.MarginLayoutParams) layoutParams).height = i16;
        ((ViewGroup.MarginLayoutParams) layoutParams).width = i16;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) (is4.a.b(sDKOAuthWechatUI.getContext(), 11) * fQ);
    }

    public final void L6(Spannable spannable, String str, String str2, String str3) {
        spannable.setSpan(new u2(getContext().getResources().getColor(R.color.f36137vo), getContext().getResources().getColor(R.color.f36139vq), this, str3), wk5.n0.I(str, str2, 0, false, 6, null), wk5.n0.I(str, str2, 0, false, 6, null) + str2.length(), 33);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ciq;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Exception {
        super.onCreate(bundle);
        setMMTitle("");
        setBackBtn(new b3(this), R.raw.icons_filled_close);
        setActionbarColor(getContext().getResources().getColor(R.color.f35332c));
        setBounceEnabled(false);
        Object value = ((oh5.n) this.f173685e).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        TextView textView = (TextView) value;
        TextPaint paint = textView.getPaint();
        if (paint != null) {
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
        }
        TextPaint paint2 = textView.getPaint();
        if (paint2 != null) {
            paint2.setStrokeWidth(0.8f);
        }
        textView.setText(textView.getContext().getResources().getString(R.string.h8o));
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ArrayList arrayList = new ArrayList();
        String string = context.getString(R.string.h8j);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        arrayList.add(string);
        String string2 = context.getString(R.string.h8k);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        arrayList.add(string2);
        String string3 = context.getString(R.string.h8m);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        arrayList.add(string3);
        String string4 = context.getString(R.string.h8n);
        kotlin.jvm.internal.o.f(string4, "getString(...)");
        arrayList.add(string4);
        AppCompatActivity context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        ArrayList arrayList2 = new ArrayList();
        if (kotlin.jvm.internal.o.b("zh_CN", com.tencent.mm.sdk.platformtools.k2.f(context2))) {
            String string5 = context2.getResources().getString(R.string.iog);
            kotlin.jvm.internal.o.f(string5, "getString(...)");
            arrayList2.add(string5);
            String string6 = context2.getResources().getString(R.string.iob);
            kotlin.jvm.internal.o.f(string6, "getString(...)");
            arrayList2.add(string6);
            String string7 = context2.getResources().getString(R.string.iod);
            kotlin.jvm.internal.o.f(string7, "getString(...)");
            arrayList2.add(string7);
            String string8 = context2.getResources().getString(R.string.io9);
            kotlin.jvm.internal.o.f(string8, "getString(...)");
            arrayList2.add(string8);
        } else {
            String string9 = context2.getResources().getString(R.string.iof);
            kotlin.jvm.internal.o.f(string9, "getString(...)");
            arrayList2.add(string9);
            String string10 = context2.getResources().getString(R.string.ioa);
            kotlin.jvm.internal.o.f(string10, "getString(...)");
            arrayList2.add(string10);
            String string11 = context2.getResources().getString(R.string.ioc);
            kotlin.jvm.internal.o.f(string11, "getString(...)");
            arrayList2.add(string11);
            String string12 = context2.getResources().getString(R.string.io8);
            kotlin.jvm.internal.o.f(string12, "getString(...)");
            arrayList2.add(string12);
        }
        Object value2 = ((oh5.n) this.f173686f).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        MMNeat7extView mMNeat7extView = (MMNeat7extView) value2;
        String str = (String) arrayList.get(0);
        String str2 = (String) arrayList.get(1);
        String str3 = (String) arrayList2.get(0);
        String str4 = (String) arrayList2.get(1);
        String string13 = mMNeat7extView.getContext().getResources().getString(R.string.h8i, str, str2);
        kotlin.jvm.internal.o.f(string13, "getString(...)");
        Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(string13);
        kotlin.jvm.internal.o.d(spannableNewSpannable);
        L6(spannableNewSpannable, string13, str, str3);
        L6(spannableNewSpannable, string13, str2, str4);
        mMNeat7extView.b(spannableNewSpannable);
        mMNeat7extView.setSpacingAdd(is4.a.b(mMNeat7extView.getContext(), 5));
        Object value3 = ((oh5.n) this.f173687g).getValue();
        kotlin.jvm.internal.o.f(value3, "getValue(...)");
        MMNeat7extView mMNeat7extView2 = (MMNeat7extView) value3;
        String str5 = (String) arrayList.get(2);
        String str6 = (String) arrayList.get(3);
        String str7 = (String) arrayList2.get(2);
        String str8 = (String) arrayList2.get(3);
        String string14 = mMNeat7extView2.getContext().getResources().getString(R.string.h8l, str5, str6);
        kotlin.jvm.internal.o.f(string14, "getString(...)");
        Spannable spannableNewSpannable2 = Spannable.Factory.getInstance().newSpannable(string14);
        kotlin.jvm.internal.o.d(spannableNewSpannable2);
        L6(spannableNewSpannable2, string14, str5, str7);
        L6(spannableNewSpannable2, string14, str6, str8);
        mMNeat7extView2.b(spannableNewSpannable2);
        mMNeat7extView2.setSpacingAdd(is4.a.b(mMNeat7extView2.getContext(), 5));
        Object value4 = ((oh5.n) this.f173688h).getValue();
        kotlin.jvm.internal.o.f(value4, "getValue(...)");
        ((Button) value4).setOnClickListener(new z2(this));
        Object value5 = ((oh5.n) this.f173689i).getValue();
        kotlin.jvm.internal.o.f(value5, "getValue(...)");
        ((Button) value5).setOnClickListener(new a3(this));
        Object value6 = ((oh5.n) this.f173690m).getValue();
        kotlin.jvm.internal.o.f(value6, "getValue(...)");
        ViewGroup.LayoutParams layoutParams = ((WeImageView) value6).getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        M6(this, (ConstraintLayout.LayoutParams) layoutParams);
        Object value7 = ((oh5.n) this.f173691n).getValue();
        kotlin.jvm.internal.o.f(value7, "getValue(...)");
        ViewGroup.LayoutParams layoutParams2 = ((WeImageView) value7).getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        M6(this, (ConstraintLayout.LayoutParams) layoutParams2);
    }
}
