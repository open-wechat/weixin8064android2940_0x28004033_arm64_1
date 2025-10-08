package com.tencent.mm.plugin.address.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.mm.ui.widget.dialog.v3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Metadata;
import tw4.d5;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\rB\u001d\b\u0016\u0012\u0006\u00100\u001a\u00020/\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u000101\u00a2\u0006\u0004\b3\u00104B'\b\u0016\u0012\u0006\u00100\u001a\u00020/\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u000101\u0012\b\b\u0002\u00105\u001a\u00020\u001b\u00a2\u0006\u0004\b3\u00106J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\u0007J\u0010\u0010\f\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rR\"\u0010\u0016\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001a\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010&\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-\u00a8\u00067"}, d2 = {"Lcom/tencent/mm/plugin/address/ui/AddrItemView;", "Landroid/widget/RelativeLayout;", "Landroid/view/View$OnClickListener;", "l", "Loh5/f0;", "setOnClickListener", "setItemCodeLLOnClickListener", "", "getText", MimeTypes.BASE_TYPE_TEXT, "setText", "getCode", "setCode", "Lcom/tencent/mm/plugin/address/ui/f;", "callback", "setStateCallback", "f", "Ljava/lang/String;", "getItemName", "()Ljava/lang/String;", "setItemName", "(Ljava/lang/String;)V", "itemName", "g", "getItemTips", "setItemTips", "itemTips", "", "h", "I", "getItemType", "()I", "setItemType", "(I)V", "itemType", "i", "getItemTextMaxLength", "setItemTextMaxLength", "itemTextMaxLength", "", "m", "Z", "getItemTextSingleLine", "()Z", "setItemTextSingleLine", "(Z)V", "itemTextSingleLine", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class AddrItemView extends RelativeLayout {

    /* renamed from: d */
    public final int f70030d;

    /* renamed from: e */
    public final int f70031e;

    /* renamed from: f, reason: from kotlin metadata */
    public String itemName;

    /* renamed from: g, reason: from kotlin metadata */
    public String itemTips;

    /* renamed from: h, reason: from kotlin metadata */
    public int itemType;

    /* renamed from: i, reason: from kotlin metadata */
    public int itemTextMaxLength;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean itemTextSingleLine;

    /* renamed from: n */
    public TextView f70037n;

    /* renamed from: o */
    public LinearLayout f70038o;

    /* renamed from: p */
    public TextView f70039p;

    /* renamed from: q */
    public MMEditText f70040q;

    /* renamed from: r */
    public WeImageView f70041r;

    /* renamed from: s */
    public f f70042s;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AddrItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public final int a() {
        boolean z16;
        MMEditText mMEditText = this.f70040q;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("itemTextET");
            throw null;
        }
        String string = mMEditText.getText().toString();
        if (string.length() == 0) {
            return 3;
        }
        if (((com.tencent.mm.smiley.w1) ((com.tencent.mm.pluginsdk.ui.span.p) bv4.n0.c(com.tencent.mm.pluginsdk.ui.span.p.class))).fa(string) || ((com.tencent.mm.smiley.w1) ((com.tencent.mm.pluginsdk.ui.span.p) bv4.n0.c(com.tencent.mm.pluginsdk.ui.span.p.class))).da(string)) {
            z16 = true;
            break;
        }
        Pattern patternCompile = Pattern.compile("[\ud83c[\udf00-\udfff]\ud83d[\udc00-\ude4f]\ud83d[\ude80-\udeff]\u2600-\u26ff\u2700-\u27bf]");
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        int length = string.length();
        int i16 = 0;
        while (i16 < length) {
            int i17 = i16 + 1;
            String strSubstring = string.substring(i16, i17);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            if (patternCompile.matcher(strSubstring).matches()) {
                z16 = true;
                break;
            }
            i16 = i17;
        }
        z16 = false;
        if (z16) {
            return 1;
        }
        if (this.itemType == 4) {
            TextView textView = this.f70039p;
            if (textView == null) {
                kotlin.jvm.internal.o.o("itemCodeTV");
                throw null;
            }
            if (kotlin.jvm.internal.o.b(textView.getText().toString(), "+86")) {
                MMEditText mMEditText2 = this.f70040q;
                if (mMEditText2 == null) {
                    kotlin.jvm.internal.o.o("itemTextET");
                    throw null;
                }
                Editable text = mMEditText2.getText();
                kotlin.jvm.internal.o.f(text, "getText(...)");
                Pattern patternCompile2 = Pattern.compile("^1[3-9]\\d{9}$");
                kotlin.jvm.internal.o.f(patternCompile2, "compile(...)");
                if (!patternCompile2.matcher(text).matches()) {
                    return 2;
                }
            }
        }
        return 0;
    }

    public final void b(boolean z16) {
        String string;
        String string2;
        if (z16) {
            MMEditText mMEditText = this.f70040q;
            if (mMEditText == null) {
                kotlin.jvm.internal.o.o("itemTextET");
                throw null;
            }
            mMEditText.setTextColor(getContext().getResources().getColor(R.color.FG_0));
        } else if (a() == 0) {
            MMEditText mMEditText2 = this.f70040q;
            if (mMEditText2 == null) {
                kotlin.jvm.internal.o.o("itemTextET");
                throw null;
            }
            mMEditText2.setTextColor(getContext().getResources().getColor(R.color.FG_0));
        } else {
            MMEditText mMEditText3 = this.f70040q;
            if (mMEditText3 == null) {
                kotlin.jvm.internal.o.o("itemTextET");
                throw null;
            }
            mMEditText3.setTextColor(getContext().getResources().getColor(R.color.Red_100));
        }
        f fVar = this.f70042s;
        if (fVar != null) {
            int i16 = this.itemType;
            int iA = a();
            WalletAddAddressUI walletAddAddressUI = ((n2) fVar).f70221a;
            WeButton weButton = walletAddAddressUI.D;
            if (weButton == null) {
                kotlin.jvm.internal.o.o("addrFinish");
                throw null;
            }
            weButton.setEnabled(walletAddAddressUI.O6());
            d5 d5Var = walletAddAddressUI.E;
            if (d5Var != null) {
                d5Var.dismiss();
            }
            if (!z16 && iA != 0 && iA != 3) {
                Map mapD = ph5.b1.d(new oh5.l(1, Integer.valueOf(R.string.g10)));
                if (iA == 2) {
                    string = walletAddAddressUI.getString(R.string.g0z);
                } else if (mapD.keySet().contains(Integer.valueOf(iA))) {
                    if (i16 == 1) {
                        string2 = walletAddAddressUI.getString(R.string.m4h);
                        kotlin.jvm.internal.o.f(string2, "getString(...)");
                    } else if (i16 == 2) {
                        string2 = walletAddAddressUI.getString(R.string.g0v);
                        kotlin.jvm.internal.o.f(string2, "getString(...)");
                    } else if (i16 == 3) {
                        string2 = walletAddAddressUI.getString(R.string.lnx);
                        kotlin.jvm.internal.o.f(string2, "getString(...)");
                    } else if (i16 != 4) {
                        string2 = "\u5b57\u6bb5";
                    } else {
                        string2 = walletAddAddressUI.getString(R.string.m1b);
                        kotlin.jvm.internal.o.f(string2, "getString(...)");
                    }
                    Integer num = (Integer) mapD.get(Integer.valueOf(iA));
                    if (num != null) {
                        string = walletAddAddressUI.getString(num.intValue(), string2);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletAddAddressUI", "showInputErrTips, errType: " + iA + " not found", null);
                        string = "";
                    }
                } else {
                    string = "";
                }
                String str = string;
                kotlin.jvm.internal.o.d(str);
                d5 d5Var2 = walletAddAddressUI.E;
                if (d5Var2 != null) {
                    d5Var2.dismiss();
                }
                walletAddAddressUI.E = v3.b(walletAddAddressUI.getContext(), R.layout.ecu, 0, 0, str, 0L);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletAddAddressUI", "showInputErrTips, itemType = " + i16 + ", errType = " + iA, null);
            }
            walletAddAddressUI.P6(walletAddAddressUI.f70098h, walletAddAddressUI.f70099i);
        }
    }

    public final String getCode() {
        TextView textView = this.f70039p;
        if (textView != null) {
            return textView.getText().toString();
        }
        kotlin.jvm.internal.o.o("itemCodeTV");
        throw null;
    }

    public final String getItemName() {
        return this.itemName;
    }

    public final int getItemTextMaxLength() {
        return this.itemTextMaxLength;
    }

    public final boolean getItemTextSingleLine() {
        return this.itemTextSingleLine;
    }

    public final String getItemTips() {
        return this.itemTips;
    }

    public final int getItemType() {
        return this.itemType;
    }

    public final String getText() {
        MMEditText mMEditText = this.f70040q;
        if (mMEditText != null) {
            return mMEditText.getText().toString();
        }
        kotlin.jvm.internal.o.o("itemTextET");
        throw null;
    }

    public final void setCode(String str) {
        if (str == null || str.length() == 0) {
            TextView textView = this.f70039p;
            if (textView != null) {
                textView.setText("+86");
                return;
            } else {
                kotlin.jvm.internal.o.o("itemCodeTV");
                throw null;
            }
        }
        if (wk5.i0.w(str, "+", false)) {
            TextView textView2 = this.f70039p;
            if (textView2 != null) {
                textView2.setText(str);
                return;
            } else {
                kotlin.jvm.internal.o.o("itemCodeTV");
                throw null;
            }
        }
        TextView textView3 = this.f70039p;
        if (textView3 != null) {
            textView3.setText("+".concat(str));
        } else {
            kotlin.jvm.internal.o.o("itemCodeTV");
            throw null;
        }
    }

    public final void setItemCodeLLOnClickListener(View.OnClickListener onClickListener) {
        LinearLayout linearLayout = this.f70038o;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(onClickListener);
        } else {
            kotlin.jvm.internal.o.o("itemCodeLL");
            throw null;
        }
    }

    public final void setItemName(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.itemName = str;
    }

    public final void setItemTextMaxLength(int i16) {
        this.itemTextMaxLength = i16;
    }

    public final void setItemTextSingleLine(boolean z16) {
        this.itemTextSingleLine = z16;
    }

    public final void setItemTips(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.itemTips = str;
    }

    public final void setItemType(int i16) {
        this.itemType = i16;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        MMEditText mMEditText = this.f70040q;
        if (mMEditText != null) {
            mMEditText.setOnClickListener(onClickListener);
        } else {
            kotlin.jvm.internal.o.o("itemTextET");
            throw null;
        }
    }

    public final void setStateCallback(f fVar) {
        this.f70042s = fVar;
    }

    public final void setText(String text) {
        kotlin.jvm.internal.o.g(text, "text");
        MMEditText mMEditText = this.f70040q;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("itemTextET");
            throw null;
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = getContext();
        ((w90.e) xVar).getClass();
        mMEditText.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, text));
        MMEditText mMEditText2 = this.f70040q;
        if (mMEditText2 == null) {
            kotlin.jvm.internal.o.o("itemTextET");
            throw null;
        }
        if (mMEditText2 == null) {
            kotlin.jvm.internal.o.o("itemTextET");
            throw null;
        }
        mMEditText2.setSelection(mMEditText2.getText().length());
        b(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddrItemView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f70030d = 1;
        this.itemName = "";
        this.itemTips = "";
        this.itemType = -1;
        this.itemTextMaxLength = 128;
        this.itemTextSingleLine = true;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, yi.t.f437015a, i16, 0);
            kotlin.jvm.internal.o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.f70030d = typedArrayObtainStyledAttributes.getInteger(3, 1);
            this.f70031e = typedArrayObtainStyledAttributes.getInteger(4, 6);
            typedArrayObtainStyledAttributes.getResourceId(1, R.drawable.b84);
            Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(5, 0));
            numValueOf = numValueOf.intValue() != 0 ? numValueOf : null;
            if (numValueOf != null) {
                String string = context.getString(numValueOf.intValue());
                kotlin.jvm.internal.o.f(string, "getString(...)");
                this.itemName = string;
            }
            Integer numValueOf2 = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(8, 0));
            numValueOf2 = numValueOf2.intValue() != 0 ? numValueOf2 : null;
            if (numValueOf2 != null) {
                String string2 = context.getString(numValueOf2.intValue());
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                this.itemTips = string2;
            }
            this.itemType = typedArrayObtainStyledAttributes.getInteger(9, 0);
            this.itemTextMaxLength = typedArrayObtainStyledAttributes.getInteger(6, 128);
            this.itemTextSingleLine = typedArrayObtainStyledAttributes.getBoolean(7, true);
            typedArrayObtainStyledAttributes.recycle();
        }
        setBackgroundResource(R.drawable.bfj);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dt5, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R.id.tab);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = viewInflate.findViewById(R.id.taa);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f70037n = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.ta7);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f70038o = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.ta8);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f70039p = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.tac);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f70040q = (MMEditText) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.ta6);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f70041r = (WeImageView) viewFindViewById6;
        if (this.itemName.length() > 0) {
            TextView textView = this.f70037n;
            if (textView == null) {
                kotlin.jvm.internal.o.o("itemNameTV");
                throw null;
            }
            textView.setText(this.itemName);
        }
        LinearLayout linearLayout = this.f70038o;
        if (linearLayout == null) {
            kotlin.jvm.internal.o.o("itemCodeLL");
            throw null;
        }
        linearLayout.setVisibility(this.itemType == 4 ? 0 : 8);
        TextView textView2 = this.f70039p;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("itemCodeTV");
            throw null;
        }
        textView2.setText("+86");
        MMEditText mMEditText = this.f70040q;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("itemTextET");
            throw null;
        }
        mMEditText.setImeOptions(this.f70031e);
        MMEditText mMEditText2 = this.f70040q;
        if (mMEditText2 == null) {
            kotlin.jvm.internal.o.o("itemTextET");
            throw null;
        }
        mMEditText2.setInputType(this.f70030d);
        MMEditText mMEditText3 = this.f70040q;
        if (mMEditText3 == null) {
            kotlin.jvm.internal.o.o("itemTextET");
            throw null;
        }
        mMEditText3.setHint(this.itemTips);
        MMEditText mMEditText4 = this.f70040q;
        if (mMEditText4 == null) {
            kotlin.jvm.internal.o.o("itemTextET");
            throw null;
        }
        mMEditText4.setSingleLine(this.itemTextSingleLine);
        if (!this.itemTextSingleLine) {
            MMEditText mMEditText5 = this.f70040q;
            if (mMEditText5 == null) {
                kotlin.jvm.internal.o.o("itemTextET");
                throw null;
            }
            mMEditText5.setInputType(131072);
            MMEditText mMEditText6 = this.f70040q;
            if (mMEditText6 == null) {
                kotlin.jvm.internal.o.o("itemTextET");
                throw null;
            }
            mMEditText6.setMaxLines(10);
            MMEditText mMEditText7 = this.f70040q;
            if (mMEditText7 == null) {
                kotlin.jvm.internal.o.o("itemTextET");
                throw null;
            }
            mMEditText7.setHorizontallyScrolling(false);
        }
        if (this.itemType == 4) {
            MMEditText mMEditText8 = this.f70040q;
            if (mMEditText8 == null) {
                kotlin.jvm.internal.o.o("itemTextET");
                throw null;
            }
            mMEditText8.setKeyListener(new g());
        }
        if (this.itemType == 1) {
            MMEditText mMEditText9 = this.f70040q;
            if (mMEditText9 == null) {
                kotlin.jvm.internal.o.o("itemTextET");
                throw null;
            }
            mMEditText9.setFocusable(false);
            MMEditText mMEditText10 = this.f70040q;
            if (mMEditText10 == null) {
                kotlin.jvm.internal.o.o("itemTextET");
                throw null;
            }
            mMEditText10.setFocusableInTouchMode(false);
            MMEditText mMEditText11 = this.f70040q;
            if (mMEditText11 == null) {
                kotlin.jvm.internal.o.o("itemTextET");
                throw null;
            }
            mMEditText11.setCursorVisible(false);
            MMEditText mMEditText12 = this.f70040q;
            if (mMEditText12 == null) {
                kotlin.jvm.internal.o.o("itemTextET");
                throw null;
            }
            mMEditText12.setKeyListener(null);
            MMEditText mMEditText13 = this.f70040q;
            if (mMEditText13 == null) {
                kotlin.jvm.internal.o.o("itemTextET");
                throw null;
            }
            mMEditText13.setOnTouchListener(new h(viewInflate));
        }
        MMEditText mMEditText14 = this.f70040q;
        if (mMEditText14 == null) {
            kotlin.jvm.internal.o.o("itemTextET");
            throw null;
        }
        mMEditText14.setFilters(new i[]{new i(this.itemTextMaxLength)});
        MMEditText mMEditText15 = this.f70040q;
        if (mMEditText15 == null) {
            kotlin.jvm.internal.o.o("itemTextET");
            throw null;
        }
        mMEditText15.setOnFocusChangeListener(new j(this, context));
        MMEditText mMEditText16 = this.f70040q;
        if (mMEditText16 == null) {
            kotlin.jvm.internal.o.o("itemTextET");
            throw null;
        }
        mMEditText16.addTextChangedListener(new k(this, context));
        MMEditText mMEditText17 = this.f70040q;
        if (mMEditText17 == null) {
            kotlin.jvm.internal.o.o("itemTextET");
            throw null;
        }
        mMEditText17.setOnEditorActionListener(new l(this, context));
        MMEditText mMEditText18 = this.f70040q;
        if (mMEditText18 == null) {
            kotlin.jvm.internal.o.o("itemTextET");
            throw null;
        }
        mMEditText18.setOnKeyListener(new m(context));
        WeImageView weImageView = this.f70041r;
        if (weImageView == null) {
            kotlin.jvm.internal.o.o("itemBtnIV");
            throw null;
        }
        weImageView.setVisibility(this.itemType != 1 ? 8 : 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddrItemView", "initView, itemType = " + this.itemType + ", itemName = " + this.itemName, null);
    }
}
