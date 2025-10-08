package com.tencent.mm.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CheckedTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.kiss.widget.textview.StaticTextView;
import com.tencent.mm.ui.base.MMVerticalTextView;
import com.tencent.mm.ui.widget.MMCollapsibleTextView;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.ui.widget.imageview.WeImageButton;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes12.dex */
public class xc implements LayoutInflater.Factory {

    /* renamed from: d, reason: collision with root package name */
    public LayoutInflater f199185d;

    /* renamed from: e, reason: collision with root package name */
    public r75.e0 f199186e;

    /* renamed from: f, reason: collision with root package name */
    public int f199187f;

    /* renamed from: g, reason: collision with root package name */
    public int f199188g;

    /* renamed from: h, reason: collision with root package name */
    public xc f199189h;

    public xc(wc wcVar) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static View b(String str, View view, Context context, AttributeSet attributeSet) {
        int attributeResourceValue;
        int attributeResourceValue2;
        int iHashCode = str.hashCode();
        if (iHashCode != -938935918 && iHashCode != 2001146706 && iHashCode != 1666676343 && iHashCode != 1601505219 && iHashCode != 776382189 && iHashCode != 1125864064 && iHashCode != -307023012 && iHashCode != 742575657 && iHashCode != 1622375284 && iHashCode != -1455429095 && iHashCode != 1690268602 && iHashCode != 321475187 && iHashCode != 913567 && iHashCode != -472572735 && iHashCode != 1967364924 && iHashCode != 295445588 && iHashCode != -720637559 && iHashCode != -124208923 && iHashCode != 310672300 && iHashCode != 1524180521 && iHashCode != -1299757303 && iHashCode != -527895810 && iHashCode != -1374364899 && iHashCode != 132421285 && iHashCode != 418111674 && iHashCode != 540561289 && iHashCode != 1079639440 && iHashCode != 2077030397 && iHashCode != 2076872964 && iHashCode != -771693267 && iHashCode != 200122345 && iHashCode != 999067519 && iHashCode != -1489232690 && iHashCode != -1259604263 && iHashCode != -1601904316 && iHashCode != 1226216429 && iHashCode != 960005444 && iHashCode != -1568925917 && iHashCode != -251296369 && iHashCode != 687897231 && iHashCode != -602931483 && iHashCode != -1992485345 && iHashCode != -1159437000 && iHashCode != 1262601901 && iHashCode != -455447493 && iHashCode != 1215740217 && iHashCode != -1142652473 && iHashCode != 863703231 && iHashCode != -978427796 && iHashCode != -602460368 && iHashCode != -529817397 && iHashCode != -1880646591 && iHashCode != -1307546587) {
            return view;
        }
        int i16 = 0;
        if (fp.b.a()) {
            if (view instanceof RadioButton) {
                RadioButton radioButton = (RadioButton) view;
                if (attributeSet != null) {
                    int attributeResourceValue3 = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "textColor", -1);
                    if (attributeResourceValue3 > 0) {
                        radioButton.setTextColor(radioButton.getContext().getResources().getColorStateList(attributeResourceValue3));
                    }
                    int[] iArr = ad.f185546e;
                    TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
                    for (int i17 = 0; i17 < 2; i17++) {
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(i17, 0);
                        if (resourceId != 0) {
                            int i18 = iArr[i17];
                            if (i18 == 16842904) {
                                radioButton.setTextColor(radioButton.getContext().getResources().getColorStateList(resourceId));
                            } else if (i18 == 16843015 && fp.b.a() && resourceId == R.drawable.axu) {
                                radioButton.setButtonDrawable(R.drawable.axv);
                            }
                        }
                    }
                }
            } else if (view instanceof Button) {
                Button button = (Button) view;
                if (attributeSet != null) {
                    int attributeResourceValue4 = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "textColor", -1);
                    if (attributeResourceValue4 > 0) {
                        button.setTextColor(button.getContext().getResources().getColorStateList(attributeResourceValue4));
                    }
                    int[] iArr2 = ad.f185545d;
                    TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2);
                    int i19 = 0;
                    for (int i26 = 2; i19 < i26; i26 = 2) {
                        int resourceId2 = typedArrayObtainStyledAttributes2.getResourceId(i19, i16);
                        if (resourceId2 != 0) {
                            int i27 = iArr2[i19];
                            if (i27 == 16842904) {
                                button.setTextColor(button.getContext().getResources().getColorStateList(resourceId2));
                            } else if (i27 == 16842964 && fp.b.a()) {
                                if (resourceId2 == R.drawable.f37860jk) {
                                    button.setBackgroundResource(R.drawable.f37861jl);
                                } else if (resourceId2 == R.drawable.f37863jo || resourceId2 == R.drawable.f37857jg) {
                                    button.setBackgroundResource(R.drawable.f37864jp);
                                } else if (resourceId2 == R.drawable.aoe) {
                                    button.setBackgroundResource(R.drawable.aog);
                                } else if (resourceId2 == R.drawable.aoi) {
                                    button.setBackgroundResource(R.drawable.aoj);
                                }
                            }
                        }
                        i19++;
                        i16 = 0;
                    }
                }
            } else {
                boolean z16 = view instanceof TextView;
                int[] iArr3 = ad.f185544c;
                if (z16) {
                    TextView textView = (TextView) view;
                    if (attributeSet != null) {
                        int attributeResourceValue5 = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "textColor", -1);
                        if (attributeResourceValue5 > 0) {
                            textView.setTextColor(textView.getContext().getResources().getColorStateList(attributeResourceValue5));
                        }
                        int attributeResourceValue6 = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "textColorHint", -1);
                        if (attributeResourceValue6 > 0) {
                            textView.setHintTextColor(textView.getContext().getResources().getColor(attributeResourceValue6));
                        }
                        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, iArr3);
                        for (int i28 = 0; i28 < 3; i28++) {
                            int resourceId3 = typedArrayObtainStyledAttributes3.getResourceId(i28, 0);
                            if (resourceId3 != 0) {
                                int i29 = iArr3[i28];
                                if (i29 == 16842904) {
                                    textView.setTextColor(textView.getContext().getResources().getColorStateList(resourceId3));
                                } else if (i29 == 16842906) {
                                    textView.setHintTextColor(textView.getContext().getResources().getColorStateList(resourceId3));
                                } else if (i29 == 16842964 && fp.b.a() && (resourceId3 == R.drawable.f37863jo || resourceId3 == R.drawable.f37857jg)) {
                                    textView.setBackgroundResource(R.drawable.f37864jp);
                                }
                            }
                        }
                    }
                } else if (view instanceof EditText) {
                    EditText editText = (EditText) view;
                    if (attributeSet != null) {
                        int attributeResourceValue7 = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "textColor", -1);
                        if (attributeResourceValue7 > 0) {
                            editText.setTextColor(editText.getContext().getResources().getColor(attributeResourceValue7));
                        }
                        int attributeResourceValue8 = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "textColorHint", -1);
                        if (attributeResourceValue8 > 0) {
                            editText.setHintTextColor(editText.getContext().getResources().getColor(attributeResourceValue8));
                        }
                        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr3);
                        for (int i36 = 0; i36 < 3; i36++) {
                            int resourceId4 = typedArrayObtainStyledAttributes4.getResourceId(i36, 0);
                            if (resourceId4 != 0) {
                                int i37 = iArr3[i36];
                                if (i37 == 16842904) {
                                    editText.setTextColor(editText.getContext().getResources().getColor(resourceId4));
                                } else if (i37 == 16842906) {
                                    editText.setHintTextColor(editText.getContext().getResources().getColorStateList(resourceId4));
                                }
                            }
                        }
                    }
                } else if (view instanceof MMNeat7extView) {
                    MMNeat7extView mMNeat7extView = (MMNeat7extView) view;
                    if (attributeSet != null) {
                        int attributeResourceValue9 = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "textColor", -1);
                        if (attributeResourceValue9 > 0) {
                            mMNeat7extView.setTextColor(mMNeat7extView.getContext().getResources().getColor(attributeResourceValue9));
                        }
                        TypedArray typedArrayObtainStyledAttributes5 = context.obtainStyledAttributes(attributeSet, iArr3);
                        for (int i38 = 0; i38 < 3; i38++) {
                            int resourceId5 = typedArrayObtainStyledAttributes5.getResourceId(i38, 0);
                            if (resourceId5 != 0 && iArr3[i38] == 16842904) {
                                mMNeat7extView.setTextColor(mMNeat7extView.getContext().getResources().getColor(resourceId5));
                            }
                        }
                    }
                }
            }
        }
        boolean z17 = view instanceof TextView;
        if (z17) {
            TextView textView2 = (TextView) view;
            float lineSpacingMultiplier = textView2.getLineSpacingMultiplier();
            float lineSpacingExtra = textView2.getLineSpacingExtra();
            if (lineSpacingMultiplier < 1.1d && lineSpacingExtra == 0.0f) {
                textView2.setLineSpacing(0.0f, 1.1f);
            }
        } else if (view instanceof MMNeat7extView) {
            MMNeat7extView mMNeat7extView2 = (MMNeat7extView) view;
            float lineSpacingMultiplier2 = mMNeat7extView2.getLineSpacingMultiplier();
            mMNeat7extView2.getLineSpacingExtra();
            if (lineSpacingMultiplier2 < 1.1d) {
                mMNeat7extView2.k(0.0f, 1.1f);
            }
        } else if (view instanceof StaticTextView) {
            StaticTextView staticTextView = (StaticTextView) view;
            float lineSpacingMultiplier3 = staticTextView.getLineSpacingMultiplier();
            float lineSpacingExtra2 = staticTextView.getLineSpacingExtra();
            if (lineSpacingMultiplier3 < 1.1d && lineSpacingExtra2 == 0.0f) {
                staticTextView.e(0.0f, 1.1f);
            }
        }
        float fQ = is4.a.q(context);
        lk.f195936b = fQ;
        if ((oj.M(fQ, is4.a.u(context)) || oj.M(fQ, is4.a.v(context))) && iHashCode != 1690268602 && iHashCode != 321475187 && iHashCode != -771693267 && iHashCode != 200122345 && iHashCode != 999067519 && iHashCode != -472572735 && iHashCode != 1967364924 && iHashCode != -602931483 && iHashCode != -1992485345 && iHashCode != -1159437000 && iHashCode != 1262601901 && iHashCode != 295445588) {
            fQ = is4.a.t(context);
        }
        int[] iArr4 = ad.f185542a;
        if (iHashCode == -938935918 || iHashCode == 1690268602 || iHashCode == 321475187 || iHashCode == 960005444 || iHashCode == 2076872964 || iHashCode == -251296369 || iHashCode == 863703231) {
            TextView textView3 = (TextView) view;
            float textSize = (textView3.getTextSize() * fQ) / is4.a.g(textView3.getContext());
            textView3.setTextSize(1, textSize);
            if (iHashCode == -251296369) {
                androidx.core.widget.a0.b(textView3, 1, (int) textSize, 1, 1);
            }
            js4.r.c(context.getAssets()).getClass();
            if (js4.r.f284061d) {
                TypedArray typedArrayObtainStyledAttributes6 = context.obtainStyledAttributes(attributeSet, iArr4);
                for (int i39 = 0; i39 < 3; i39++) {
                    int resourceId6 = typedArrayObtainStyledAttributes6.getResourceId(i39, 0);
                    if (resourceId6 != 0) {
                        int i46 = iArr4[i39];
                        if (i46 == 16843379) {
                            textView3.setContentDescription(context.getString(resourceId6));
                        } else if (i46 == 16843088) {
                            textView3.setHint(context.getString(resourceId6));
                        } else {
                            textView3.setText(context.getString(resourceId6));
                        }
                    }
                }
                typedArrayObtainStyledAttributes6.recycle();
            } else {
                t05.c.f360109a.a(view, 1);
            }
        } else if (iHashCode == 2001146706 || iHashCode == 687897231) {
            Button button2 = (Button) view;
            float textSize2 = (button2.getTextSize() * fQ) / is4.a.g(button2.getContext());
            button2.setTextSize(1, textSize2);
            if (iHashCode == 687897231) {
                androidx.core.widget.a0.b(button2, 1, (int) textSize2, 1, 1);
            }
            js4.r.c(context.getAssets()).getClass();
            if (js4.r.f284061d) {
                TypedArray typedArrayObtainStyledAttributes7 = context.obtainStyledAttributes(attributeSet, iArr4);
                int i47 = 0;
                for (int i48 = 3; i47 < i48; i48 = 3) {
                    int resourceId7 = typedArrayObtainStyledAttributes7.getResourceId(i47, 0);
                    if (resourceId7 != 0) {
                        int i49 = iArr4[i47];
                        if (i49 == 16843379) {
                            button2.setContentDescription(context.getString(resourceId7));
                        } else if (i49 == 16843088) {
                            button2.setHint(context.getString(resourceId7));
                        } else {
                            button2.setText(context.getString(resourceId7));
                        }
                    }
                    i47++;
                }
                typedArrayObtainStyledAttributes7.recycle();
            }
        } else if (iHashCode == 1666676343 || iHashCode == 913567 || iHashCode == -720637559 || iHashCode == -124208923 || iHashCode == 132421285 || iHashCode == 310672300 || iHashCode == 1524180521 || iHashCode == -1489232690) {
            EditText editText2 = (EditText) view;
            editText2.setTextSize(1, (editText2.getTextSize() * fQ) / is4.a.g(editText2.getContext()));
            js4.r.c(context.getAssets()).getClass();
            if (js4.r.f284061d) {
                TypedArray typedArrayObtainStyledAttributes8 = context.obtainStyledAttributes(attributeSet, iArr4);
                for (int i56 = 0; i56 < 3; i56++) {
                    int resourceId8 = typedArrayObtainStyledAttributes8.getResourceId(i56, 0);
                    if (resourceId8 != 0) {
                        int i57 = iArr4[i56];
                        if (i57 == 16843379) {
                            editText2.setContentDescription(context.getString(resourceId8));
                        } else if (i57 == 16843088) {
                            editText2.setHint(context.getString(resourceId8));
                        } else {
                            editText2.setText(context.getString(resourceId8));
                        }
                    }
                }
                typedArrayObtainStyledAttributes8.recycle();
            } else {
                t05.c.f360109a.a(view, 1);
            }
        } else if (iHashCode == -602460368 || iHashCode == -529817397 || iHashCode == -978427796 || iHashCode == -1880646591) {
            t05.c.f360109a.a(view, 1);
        } else if (iHashCode == -602931483 || iHashCode == -1992485345 || iHashCode == 1262601901) {
            d55.g gVar = (d55.g) view;
            gVar.setTextSize(1, (gVar.getTextSize() * fQ) / is4.a.g(gVar.o()));
            js4.r.c(context.getAssets()).getClass();
            if (js4.r.f284061d) {
                TypedArray typedArrayObtainStyledAttributes9 = context.obtainStyledAttributes(attributeSet, iArr4);
                for (int i58 = 0; i58 < 3; i58++) {
                    int resourceId9 = typedArrayObtainStyledAttributes9.getResourceId(i58, 0);
                    if (resourceId9 != 0) {
                        int i59 = iArr4[i58];
                        if (i59 == 16843379) {
                            gVar.setContentDescription(context.getString(resourceId9));
                        } else if (i59 == 16843088) {
                            gVar.setHint(context.getString(resourceId9));
                        } else {
                            gVar.setText(context.getString(resourceId9));
                        }
                    }
                }
                typedArrayObtainStyledAttributes9.recycle();
            } else {
                Editable text = gVar.getText();
                if (!TextUtils.isEmpty(text)) {
                    gVar.setText(zc.c(text));
                }
                CharSequence hint = gVar.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    gVar.setHint(zc.c(hint));
                }
                CharSequence contentDescription = gVar.getContentDescription();
                if (!TextUtils.isEmpty(contentDescription)) {
                    gVar.setContentDescription(zc.c(contentDescription));
                }
                t05.c.f360109a.a(view, 1);
            }
        } else if (iHashCode == 1601505219) {
            CheckBox checkBox = (CheckBox) view;
            checkBox.setTextSize(1, (checkBox.getTextSize() * fQ) / is4.a.g(checkBox.getContext()));
            js4.r.c(context.getAssets()).getClass();
            if (js4.r.f284061d) {
                TypedArray typedArrayObtainStyledAttributes10 = context.obtainStyledAttributes(attributeSet, iArr4);
                for (int i66 = 0; i66 < 3; i66++) {
                    int resourceId10 = typedArrayObtainStyledAttributes10.getResourceId(i66, 0);
                    if (resourceId10 != 0) {
                        int i67 = iArr4[i66];
                        if (i67 == 16843379) {
                            checkBox.setContentDescription(context.getString(resourceId10));
                        } else if (i67 == 16843088) {
                            checkBox.setHint(context.getString(resourceId10));
                        } else {
                            checkBox.setText(context.getString(resourceId10));
                        }
                    }
                }
                typedArrayObtainStyledAttributes10.recycle();
            }
        } else if (iHashCode == 1125864064) {
            ImageView imageView = (ImageView) view;
            js4.r.c(context.getAssets()).getClass();
            if (js4.r.f284061d) {
                TypedArray typedArrayObtainStyledAttributes11 = context.obtainStyledAttributes(attributeSet, ad.f185543b);
                for (int i68 = 0; i68 < 1; i68++) {
                    int resourceId11 = typedArrayObtainStyledAttributes11.getResourceId(i68, 0);
                    if (resourceId11 != 0 && ad.f185543b[i68] == 16843379) {
                        imageView.setContentDescription(context.getString(resourceId11));
                    }
                }
                typedArrayObtainStyledAttributes11.recycle();
            } else {
                CharSequence contentDescription2 = imageView.getContentDescription();
                if (!TextUtils.isEmpty(contentDescription2)) {
                    imageView.setContentDescription(zc.c(contentDescription2));
                }
            }
        } else if (iHashCode == -307023012) {
            if (fp.b.a()) {
                WeImageView weImageView = (WeImageView) view;
                if (attributeSet != null && (attributeResourceValue2 = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res-auto", "iconColor", -1)) > 0) {
                    weImageView.setIconColor(weImageView.getContext().getResources().getColor(attributeResourceValue2));
                }
            }
        } else if (iHashCode == 742575657) {
            if (fp.b.a()) {
                WeImageButton weImageButton = (WeImageButton) view;
                if (attributeSet != null && (attributeResourceValue = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res-auto", "btnIconColor", -1)) > 0) {
                    weImageButton.setIconColor(weImageButton.getContext().getResources().getColor(attributeResourceValue));
                }
            }
        } else if (iHashCode == -472572735) {
            MMNeat7extView mMNeat7extView3 = (MMNeat7extView) view;
            mMNeat7extView3.l(1, (mMNeat7extView3.getTextSize() * fQ) / is4.a.g(mMNeat7extView3.getContext()));
            zc.a(mMNeat7extView3);
            t05.c.f360109a.a(view, 1);
        } else if (iHashCode == 1967364924) {
            MMNeat7extView mMNeat7extView4 = (MMNeat7extView) view;
            mMNeat7extView4.l(1, (mMNeat7extView4.getTextSize() * fQ) / is4.a.g(mMNeat7extView4.getContext()));
            zc.a(mMNeat7extView4);
            t05.c.f360109a.a(view, 1);
        } else if (iHashCode == -1568925917) {
            MMVerticalTextView mMVerticalTextView = (MMVerticalTextView) view;
            mMVerticalTextView.setTextSize(mMVerticalTextView.getTextSize() * fQ);
        } else if (iHashCode == 295445588) {
            MMCollapsibleTextView mMCollapsibleTextView = (MMCollapsibleTextView) view;
            mMCollapsibleTextView.K(1, (mMCollapsibleTextView.getTextSize() * fQ) / is4.a.g(mMCollapsibleTextView.getContext()));
        } else {
            if (iHashCode == -1601904316) {
                t05.c.f360109a.a(view, 1);
            }
            if (z17) {
                TextView textView4 = (TextView) view;
                textView4.setTextSize(1, (textView4.getTextSize() * fQ) / is4.a.g(textView4.getContext()));
            }
        }
        return view;
    }

    public View a(String str, Context context, AttributeSet attributeSet) throws InflateException, ClassNotFoundException {
        int iHashCode = str.hashCode();
        View linearLayout = iHashCode == 1127291599 ? new LinearLayout(context, attributeSet) : iHashCode == 1125864064 ? new ImageView(context, attributeSet) : iHashCode == -938935918 ? new TextView(context, attributeSet) : iHashCode == 2001146706 ? new Button(context, attributeSet) : iHashCode == 1666676343 ? new EditText(context, attributeSet) : iHashCode == 1601505219 ? new CheckBox(context, attributeSet) : iHashCode == 1310765783 ? new FrameLayout(context, attributeSet) : iHashCode == -443652810 ? new RelativeLayout(context, attributeSet) : iHashCode == -1455429095 ? new CheckedTextView(context, attributeSet) : iHashCode == 1410352259 ? new ListView(context, attributeSet) : iHashCode == 2666181 ? new View(context, attributeSet) : iHashCode == 1260470547 ? new ViewStub(context, attributeSet) : iHashCode == -1406842887 ? new WebView(context, attributeSet) : iHashCode == -1495589242 ? new ProgressBar(context, attributeSet) : null;
        if (linearLayout == null && str.indexOf(".") > 0) {
            linearLayout = this.f199185d.createView(str, null, attributeSet);
        }
        if (linearLayout == null) {
            linearLayout = this.f199185d.createView(str, "android.widget.", attributeSet);
        }
        if (linearLayout == null) {
            linearLayout = this.f199185d.createView(str, "android.view.", attributeSet);
        }
        if (linearLayout != null) {
            linearLayout.setTag(R.id.f43405tz3, Integer.valueOf(this.f199187f));
            linearLayout.setTag(R.id.nwa, Integer.valueOf(ad.f185547f));
        }
        return linearLayout;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewE;
        xc xcVar;
        View view = null;
        try {
            r75.e0 e0Var = this.f199186e;
            viewE = e0Var != null ? ((r75.g) e0Var).e(context, attributeSet, str, this.f199188g) : null;
            if (viewE == null) {
                try {
                    viewE = a(str, context, attributeSet);
                    if (viewE == null && (xcVar = this.f199189h) != null) {
                        viewE = xcVar.onCreateView(str, context, attributeSet);
                    }
                    lw4.h hVar = lw4.h.f301234a;
                    if (viewE != null) {
                        b(str, viewE, context, attributeSet);
                        if (viewE instanceof TextView) {
                            zc.b((TextView) viewE);
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMLayoutInflater", "Inflate view, ClassNotFound ".concat(str), null);
                    }
                } catch (InflateException e16) {
                    e = e16;
                    view = viewE;
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMLayoutInflater", "[cpan] Inflate failed. name:%s. Use default Inflate. Exception:%s", str, e.getMessage());
                    return view;
                } catch (ClassNotFoundException e17) {
                    e = e17;
                    view = viewE;
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMLayoutInflater", "[cpan] class not found. name:%s. Use default Inflate. Exception:%s", str, e.getMessage());
                    return view;
                } catch (Exception e18) {
                    e = e18;
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMLayoutInflater", e, null, new Object[0]);
                    return viewE;
                }
            }
            if (viewE instanceof ViewStub) {
                ((ViewStub) viewE).setLayoutInflater(this.f199185d);
            }
            this.f199188g++;
            return viewE;
        } catch (InflateException e19) {
            e = e19;
        } catch (ClassNotFoundException e26) {
            e = e26;
        } catch (Exception e27) {
            e = e27;
            viewE = null;
        }
    }
}
