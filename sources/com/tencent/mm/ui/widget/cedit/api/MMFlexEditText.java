package com.tencent.mm.ui.widget.cedit.api;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.InputConnection;
import android.widget.FrameLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import d55.d;
import d55.e;
import d55.f;
import d55.g;
import d55.k;
import hh0.a;
import iw4.l;
import java.util.HashMap;
import k55.j;
import k55.k0;
import k55.q;
import k55.u;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oa.b;
import y45.e1;
import y45.i1;

@Metadata(d1 = {"\u0000\u00da\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u008d\u0001B*\b\u0016\u0012\b\u0010\u0086\u0001\u001a\u00030\u0085\u0001\u0012\n\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u0001\u0012\u0007\u0010\u0089\u0001\u001a\u00020\n\u00a2\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001B!\b\u0016\u0012\b\u0010\u0086\u0001\u001a\u00030\u0085\u0001\u0012\n\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u0001\u00a2\u0006\u0006\b\u008a\u0001\u0010\u008c\u0001J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0012\u0010\u000f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\nH\u0016J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\nH\u0016J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\nH\u0016J\b\u0010\u0016\u001a\u00020\nH\u0016J\u0010\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\n\u0010\u001a\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u001c\u001a\u00020\u001bH\u0016J\b\u0010\u001e\u001a\u00020\u001dH\u0016J\b\u0010\u001f\u001a\u00020\nH\u0016J\u0010\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020 H\u0016J\b\u0010#\u001a\u00020\nH\u0016J\u0010\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020\nH\u0016J\n\u0010'\u001a\u0004\u0018\u00010&H\u0016J\b\u0010)\u001a\u00020(H\u0016J\u0012\u0010+\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010-\u001a\u00020\b2\u0006\u0010,\u001a\u00020\nH\u0016J\b\u0010.\u001a\u00020\nH\u0016J\u0012\u00101\u001a\u00020\b2\b\u00100\u001a\u0004\u0018\u00010/H\u0016J\u001d\u00105\u001a\u00020\b2\f\u00104\u001a\b\u0012\u0004\u0012\u00020302H\u0016\u00a2\u0006\u0004\b5\u00106J\u0010\u00108\u001a\u00020\b2\u0006\u00107\u001a\u00020\nH\u0016J\u0010\u0010:\u001a\u00020\b2\u0006\u00109\u001a\u00020\u001bH\u0016J\b\u0010;\u001a\u00020\nH\u0016J\u0012\u0010=\u001a\u00020\b2\b\u00100\u001a\u0004\u0018\u00010<H\u0016J\u0010\u0010@\u001a\u00020\b2\u0006\u0010?\u001a\u00020>H\u0016J\n\u0010B\u001a\u0004\u0018\u00010AH\u0016J\u0010\u0010D\u001a\u00020\b2\u0006\u0010C\u001a\u00020\nH\u0016J\b\u0010E\u001a\u00020\nH\u0016J\u0010\u0010G\u001a\u00020\b2\u0006\u00100\u001a\u00020FH\u0016J\u0010\u0010I\u001a\u00020\b2\u0006\u00100\u001a\u00020HH\u0016J\u0012\u0010K\u001a\u00020\b2\b\u00100\u001a\u0004\u0018\u00010JH\u0016J\u0010\u0010M\u001a\u00020\b2\u0006\u0010L\u001a\u00020\nH\u0016J\u0010\u0010O\u001a\u00020\b2\u0006\u0010N\u001a\u00020(H\u0016J\u0012\u0010Q\u001a\u00020\b2\b\u0010P\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010R\u001a\u0004\u0018\u00010\u0006H\u0017J\b\u0010T\u001a\u00020SH\u0016J\u0012\u0010W\u001a\u00020\b2\b\u0010V\u001a\u0004\u0018\u00010UH\u0016J\n\u0010Y\u001a\u0004\u0018\u00010XH\u0016J\n\u0010Z\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\\\u001a\u0004\u0018\u00010[H\u0016J\u0012\u0010^\u001a\u00020\b2\b\u00100\u001a\u0004\u0018\u00010]H\u0016J\u0012\u0010`\u001a\u00020\b2\b\u0010?\u001a\u0004\u0018\u00010_H\u0016J\b\u0010a\u001a\u00020\u0002H\u0016R\"\u0010h\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010l\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bi\u0010c\u001a\u0004\bj\u0010e\"\u0004\bk\u0010gR$\u0010p\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bm\u0010c\u001a\u0004\bn\u0010e\"\u0004\bo\u0010gR$\u0010t\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bq\u0010c\u001a\u0004\br\u0010e\"\u0004\bs\u0010gR$\u0010{\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR$\u0010\u007f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b|\u0010v\u001a\u0004\b}\u0010x\"\u0004\b~\u0010zR\u001c\u0010\u0084\u0001\u001a\u00030\u0080\u00018\u0006\u00a2\u0006\u000f\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0005\bT\u0010\u0083\u0001\u00a8\u0006\u008e\u0001"}, d2 = {"Lcom/tencent/mm/ui/widget/cedit/api/MMFlexEditText;", "Landroid/widget/FrameLayout;", "Ld55/g;", "getImpl", "Landroid/text/Editable;", "getText", "", MimeTypes.BASE_TYPE_TEXT, "Loh5/f0;", "setText", "", "imeOptions", "setImeOptions", "Landroid/graphics/drawable/Drawable;", "drawable", "setTextCursorDrawable", "breakStrategy", "setBreakStrategy", "maxPixels", "setMaxHeight", "maxLines", "setMaxLines", "getImeOptions", "Landroid/view/ActionMode$Callback;", "actionModeCallback", "setCustomSelectionActionModeCallback", "getPasterContent", "", "getSimilarPasteChange", "", "getSimilarPasteSeqStr", "getSelectionStart", "Ly45/i1;", "keyCodeEnterListener", "setKeyCodeEnterListener", "getLineCount", b.INDEX, "setSelection", "Landroid/view/inputmethod/InputConnection;", "getInputConnection", "", "getTextSize", "hint", "setHint", "type", "setInputType", "getInputType", "Landroid/view/View$OnDragListener;", "l", "setOnDragListener", "", "Landroid/text/InputFilter;", "filters", "setFilters", "([Landroid/text/InputFilter;)V", "color", "setTextColor", "enableSendBtn", "setEnableSendBtn", "getPasterLen", "Landroid/view/View$OnClickListener;", "setOnClickListener", "Ly45/e1;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setBackListener", "Landroid/text/TextPaint;", "getPaint", "visibility", "setVisibility", "getVisibility", "Landroid/view/View$OnTouchListener;", "setOnTouchListener", "Landroid/view/View$OnFocusChangeListener;", "setOnFocusChangeListener", "Landroid/view/View$OnLongClickListener;", "setOnLongClickListener", "parsterLen", "setPasterLen", "alpha", "setAlpha", "contentDescription", "setContentDescription", "getContentDescription", "Liw4/g;", "getSizeAnimController", "Ld55/d;", "callback", "setImeSendImageCallback", "Lk55/k0;", "getSelectHelper", "getHint", "Landroid/text/Layout;", "getLayout", "Landroid/view/View$OnKeyListener;", "setOnKeyListener", "Ld55/f;", "setSelectionChangedListener", "getRealEditText", "d", "Ljava/lang/String;", "getDEF_EDT_SYS_CLASS", "()Ljava/lang/String;", "setDEF_EDT_SYS_CLASS", "(Ljava/lang/String;)V", "DEF_EDT_SYS_CLASS", "e", "getDEF_EDT_CUSTOM_CLASS", "setDEF_EDT_CUSTOM_CLASS", "DEF_EDT_CUSTOM_CLASS", "f", "getEdtSysClass", "setEdtSysClass", "edtSysClass", "g", "getEdtCustomClass", "setEdtCustomClass", "edtCustomClass", "h", "Ld55/g;", "getEdtSys", "()Ld55/g;", "setEdtSys", "(Ld55/g;)V", "edtSys", "i", "getEdtCustom", "setEdtCustom", "edtCustom", "Liw4/l;", "n", "Liw4/l;", "()Liw4/l;", "sizeAnimController", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "d55/k", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class MMFlexEditText extends FrameLayout implements g {

    /* renamed from: p, reason: collision with root package name */
    public static final k f198159p = new k(null);

    /* renamed from: q, reason: collision with root package name */
    public static final HashMap f198160q = new HashMap(16);

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public String DEF_EDT_SYS_CLASS;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public String DEF_EDT_CUSTOM_CLASS;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public String edtSysClass;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public String edtCustomClass;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public g edtSys;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public g edtCustom;

    /* renamed from: m, reason: collision with root package name */
    public Boolean f198167m;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public final l sizeAnimController;

    /* renamed from: o, reason: collision with root package name */
    public final String f198169o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMFlexEditText(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.DEF_EDT_SYS_CLASS = "com.tencent.mm.ui.widget.MMEditText";
        this.DEF_EDT_CUSTOM_CLASS = "com.tencent.mm.ui.widget.cedit.api.MMCustomEditText";
        this.edtSysClass = "com.tencent.mm.ui.widget.MMEditText";
        this.edtCustomClass = "com.tencent.mm.ui.widget.cedit.api.MMCustomEditText";
        this.sizeAnimController = new l(this);
        String str = "MicroMsg.MMFlexEditText@" + hashCode();
        this.f198169o = str;
        m2.j(str, "init with defStyle", null);
        s(context, attributeSet);
        this.edtCustom = r(this.edtCustomClass, context, attributeSet, i16);
        this.edtSys = r(this.edtSysClass, context, attributeSet, i16);
        setPadding(0, 0, 0, 0);
        b(true);
        d55.l lVar = new d55.l(this);
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.addTextChangedListener(lVar);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.addTextChangedListener(lVar);
        }
    }

    private final g getImpl() {
        Boolean bool = this.f198167m;
        o.d(bool);
        return bool.booleanValue() ? this.edtSys : this.edtCustom;
    }

    @Override // d55.g
    public void a(String sysMenuConfig, String lang, u menuCallback, q qVar) {
        o.g(sysMenuConfig, "sysMenuConfig");
        o.g(lang, "lang");
        o.g(menuCallback, "menuCallback");
        g gVar = this.edtCustom;
        if (gVar != null) {
            gVar.a(sysMenuConfig, lang, menuCallback, qVar);
        }
        g gVar2 = this.edtSys;
        if (gVar2 != null) {
            gVar2.a(sysMenuConfig, lang, menuCallback, qVar);
        }
    }

    @Override // android.view.View, d55.g
    public void addOnLayoutChangeListener(View.OnLayoutChangeListener listener) {
        o.g(listener, "listener");
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.addOnLayoutChangeListener(listener);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.addOnLayoutChangeListener(listener);
        }
    }

    @Override // d55.g
    public void addTextChangedListener(TextWatcher watcher) {
        o.g(watcher, "watcher");
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.addTextChangedListener(watcher);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.addTextChangedListener(watcher);
        }
    }

    @Override // d55.g
    public void append(CharSequence charSequence) {
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.append(charSequence);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.append(charSequence);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d55.g
    public void b(boolean z16) {
        g gVar;
        g gVar2;
        m2.j(this.f198169o, "refresh isUseSys:%s, mUseSys:%s", Boolean.valueOf(z16), this.f198167m);
        g gVar3 = this.edtCustom;
        if ((gVar3 != null && gVar3.e()) != false) {
            z16 = true;
        }
        Boolean bool = this.f198167m;
        if (bool == null || !o.b(bool, Boolean.valueOf(z16))) {
            Boolean boolValueOf = Boolean.valueOf(z16);
            this.f198167m = boolValueOf;
            if (o.b(boolValueOf, Boolean.TRUE)) {
                g gVar4 = this.edtSys;
                if ((gVar4 != null ? gVar4.g() : null) == null) {
                    g gVar5 = this.edtSys;
                    addView(gVar5 != null ? gVar5.view() : null);
                }
                g gVar6 = this.edtSys;
                if (gVar6 != null) {
                    gVar6.setVisibility(0);
                }
                g gVar7 = this.edtCustom;
                if ((gVar7 != null ? gVar7.g() : null) == null || (gVar2 = this.edtCustom) == null) {
                    return;
                }
                gVar2.setVisibility(8);
                return;
            }
            d55.b.a(9);
            g gVar8 = this.edtSys;
            if ((gVar8 != null ? gVar8.g() : null) != null && (gVar = this.edtSys) != null) {
                gVar.setVisibility(8);
            }
            g gVar9 = this.edtCustom;
            if ((gVar9 != null ? gVar9.g() : null) == null) {
                g gVar10 = this.edtCustom;
                addView(gVar10 != null ? gVar10.view() : null);
            }
            g gVar11 = this.edtCustom;
            if (gVar11 == null) {
                return;
            }
            gVar11.setVisibility(0);
        }
    }

    @Override // d55.g
    public void c(e l16) {
        o.g(l16, "l");
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.c(l16);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.c(l16);
        }
    }

    @Override // d55.g
    public void clearComposingText() {
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.clearComposingText();
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.clearComposingText();
        }
    }

    @Override // android.view.ViewGroup, android.view.View, d55.g
    public void clearFocus() {
        g gVar = this.edtCustom;
        if (gVar != null) {
            gVar.clearFocus();
        }
        g gVar2 = this.edtSys;
        if (gVar2 != null) {
            gVar2.clearFocus();
        }
    }

    @Override // d55.g
    public void d(j jVar) {
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.d(jVar);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.d(jVar);
        }
    }

    @Override // d55.g
    public void destroy() {
        g gVar = this.edtCustom;
        if (gVar != null) {
            gVar.destroy();
        }
        g gVar2 = this.edtSys;
        if (gVar2 != null) {
            gVar2.destroy();
        }
    }

    @Override // d55.g
    public boolean e() {
        return false;
    }

    @Override // d55.g
    public void f() {
        if (o.b(this.f198167m, Boolean.TRUE)) {
            g gVar = this.edtSys;
            if (gVar == null || gVar == null) {
                return;
            }
            gVar.f();
            return;
        }
        g gVar2 = this.edtCustom;
        if (gVar2 == null || gVar2 == null) {
            return;
        }
        gVar2.f();
    }

    @Override // d55.g
    public ViewParent g() {
        ViewParent parent = getParent();
        o.f(parent, "getParent(...)");
        return parent;
    }

    @Override // android.view.View, d55.g
    public CharSequence getContentDescription() {
        if (o.b(this.f198167m, Boolean.TRUE)) {
            g gVar = this.edtSys;
            if (gVar != null) {
                if (gVar != null) {
                    return gVar.getContentDescription();
                }
                return null;
            }
        } else {
            g gVar2 = this.edtCustom;
            if (gVar2 != null) {
                if (gVar2 != null) {
                    return gVar2.getContentDescription();
                }
                return null;
            }
        }
        return super.getContentDescription();
    }

    public final String getDEF_EDT_CUSTOM_CLASS() {
        return this.DEF_EDT_CUSTOM_CLASS;
    }

    public final String getDEF_EDT_SYS_CLASS() {
        return this.DEF_EDT_SYS_CLASS;
    }

    public final g getEdtCustom() {
        return this.edtCustom;
    }

    public final String getEdtCustomClass() {
        return this.edtCustomClass;
    }

    public final g getEdtSys() {
        return this.edtSys;
    }

    public final String getEdtSysClass() {
        return this.edtSysClass;
    }

    @Override // d55.g
    public CharSequence getHint() {
        if (o.b(this.f198167m, Boolean.TRUE)) {
            g gVar = this.edtSys;
            if (gVar == null || gVar == null) {
                return null;
            }
            return gVar.getHint();
        }
        g gVar2 = this.edtCustom;
        if (gVar2 == null || gVar2 == null) {
            return null;
        }
        return gVar2.getHint();
    }

    @Override // d55.g
    public int getImeOptions() {
        if (o.b(this.f198167m, Boolean.TRUE)) {
            g gVar = this.edtSys;
            if (gVar != null) {
                return gVar.getImeOptions();
            }
            return 0;
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            return gVar2.getImeOptions();
        }
        return 0;
    }

    @Override // d55.g
    public InputConnection getInputConnection() {
        if (o.b(this.f198167m, Boolean.TRUE)) {
            g gVar = this.edtSys;
            if (gVar != null) {
                return gVar.getInputConnection();
            }
            return null;
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            return gVar2.getInputConnection();
        }
        return null;
    }

    @Override // d55.g
    public Bundle getInputExtras(boolean z16) {
        if (o.b(this.f198167m, Boolean.TRUE)) {
            g gVar = this.edtSys;
            if (gVar != null) {
                return gVar.getInputExtras(z16);
            }
            return null;
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            return gVar2.getInputExtras(z16);
        }
        return null;
    }

    @Override // d55.g
    public int getInputType() {
        if (o.b(this.f198167m, Boolean.TRUE)) {
            g gVar = this.edtSys;
            if (gVar != null) {
                return gVar.getInputType();
            }
            return 0;
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            return gVar2.getInputType();
        }
        return 0;
    }

    @Override // d55.g
    public Layout getLayout() {
        if (o.b(this.f198167m, Boolean.TRUE)) {
            g gVar = this.edtSys;
            if (gVar != null) {
                return gVar.getLayout();
            }
            return null;
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            return gVar2.getLayout();
        }
        return null;
    }

    @Override // d55.g
    public int getLineCount() {
        if (o.b(this.f198167m, Boolean.TRUE)) {
            g gVar = this.edtSys;
            if (gVar != null) {
                return gVar.getLineCount();
            }
            return 0;
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            return gVar2.getLineCount();
        }
        return 0;
    }

    @Override // d55.g
    public TextPaint getPaint() {
        if (o.b(this.f198167m, Boolean.TRUE)) {
            g gVar = this.edtSys;
            if (gVar != null) {
                return gVar.getPaint();
            }
            return null;
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            return gVar2.getPaint();
        }
        return null;
    }

    @Override // d55.g
    public CharSequence getPasterContent() {
        if (o.b(this.f198167m, Boolean.TRUE)) {
            g gVar = this.edtSys;
            if (gVar != null) {
                return gVar.getPasterContent();
            }
            return null;
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            return gVar2.getPasterContent();
        }
        return null;
    }

    @Override // d55.g
    public int getPasterLen() {
        if (o.b(this.f198167m, Boolean.TRUE)) {
            g gVar = this.edtSys;
            if (gVar != null) {
                return gVar.getPasterLen();
            }
            return 0;
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            return gVar2.getPasterLen();
        }
        return 0;
    }

    @Override // d55.g
    public g getRealEditText() {
        g gVar = o.b(this.f198167m, Boolean.TRUE) ? this.edtSys : this.edtCustom;
        return gVar == null ? this : gVar;
    }

    @Override // d55.g
    public k0 getSelectHelper() {
        if (o.b(this.f198167m, Boolean.TRUE)) {
            g gVar = this.edtSys;
            if (gVar != null) {
                return gVar.getSelectHelper();
            }
            return null;
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            return gVar2.getSelectHelper();
        }
        return null;
    }

    @Override // d55.g
    public int getSelectionStart() {
        if (o.b(this.f198167m, Boolean.TRUE)) {
            g gVar = this.edtSys;
            if (gVar != null) {
                return gVar.getSelectionStart();
            }
            return 0;
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            return gVar2.getSelectionStart();
        }
        return 0;
    }

    @Override // d55.g
    public boolean getSimilarPasteChange() {
        if (o.b(this.f198167m, Boolean.TRUE)) {
            g gVar = this.edtSys;
            if (gVar != null) {
                return gVar.getSimilarPasteChange();
            }
            return false;
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            return gVar2.getSimilarPasteChange();
        }
        return false;
    }

    @Override // d55.g
    public String getSimilarPasteSeqStr() {
        String similarPasteSeqStr;
        if (o.b(this.f198167m, Boolean.TRUE)) {
            g gVar = this.edtSys;
            similarPasteSeqStr = gVar != null ? gVar.getSimilarPasteSeqStr() : null;
            if (similarPasteSeqStr == null) {
                return "";
            }
        } else {
            g gVar2 = this.edtCustom;
            similarPasteSeqStr = gVar2 != null ? gVar2.getSimilarPasteSeqStr() : null;
            if (similarPasteSeqStr == null) {
                return "";
            }
        }
        return similarPasteSeqStr;
    }

    @Override // d55.g
    public final l getSizeAnimController() {
        return this.sizeAnimController;
    }

    @Override // d55.g, android.widget.TextView
    public Editable getText() {
        if (o.b(this.f198167m, Boolean.TRUE)) {
            g gVar = this.edtSys;
            if (gVar != null) {
                return gVar.getText();
            }
            return null;
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            return gVar2.getText();
        }
        return null;
    }

    @Override // d55.g
    public float getTextSize() {
        if (o.b(this.f198167m, Boolean.TRUE)) {
            g gVar = this.edtSys;
            if (gVar != null) {
                return gVar.getTextSize();
            }
            return 0.0f;
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            return gVar2.getTextSize();
        }
        return 0.0f;
    }

    @Override // android.view.View, d55.g
    public int getVisibility() {
        Boolean bool = this.f198167m;
        if (bool == null) {
            return super.getVisibility();
        }
        if (o.b(bool, Boolean.TRUE)) {
            g gVar = this.edtSys;
            return gVar != null ? gVar.getVisibility() : super.getVisibility();
        }
        g gVar2 = this.edtCustom;
        return gVar2 != null ? gVar2.getVisibility() : super.getVisibility();
    }

    @Override // d55.g
    public void h() {
        if (o.b(this.f198167m, Boolean.TRUE)) {
            g gVar = this.edtSys;
            if (gVar != null) {
                gVar.h();
                return;
            }
            return;
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.h();
        }
    }

    @Override // d55.g
    public int i() {
        if (o.b(this.f198167m, Boolean.TRUE)) {
            g gVar = this.edtSys;
            if (gVar != null) {
                return gVar.i();
            }
            return 0;
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            return gVar2.i();
        }
        return 0;
    }

    @Override // d55.g
    public boolean j() {
        boolean zJ = false;
        try {
            if (o.b(this.f198167m, Boolean.TRUE)) {
                g gVar = this.edtSys;
                if (gVar != null) {
                    zJ = gVar.j();
                }
            } else {
                g gVar2 = this.edtCustom;
                if (gVar2 != null) {
                    zJ = gVar2.j();
                }
            }
        } catch (Throwable unused) {
        }
        return zJ;
    }

    @Override // d55.g
    public View k() {
        return this;
    }

    @Override // d55.g
    public void l(boolean z16) {
        if (o.b(this.f198167m, Boolean.TRUE)) {
            g gVar = this.edtSys;
            if (gVar != null) {
                gVar.l(z16);
                return;
            }
            return;
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.l(z16);
        }
    }

    @Override // d55.g
    public int length() {
        if (o.b(this.f198167m, Boolean.TRUE)) {
            g gVar = this.edtSys;
            if (gVar != null) {
                return gVar.length();
            }
            return 0;
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            return gVar2.length();
        }
        return 0;
    }

    @Override // d55.g
    public void m(String text) {
        o.g(text, "text");
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.m(text);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.m(text);
        }
    }

    @Override // d55.g
    public void n() {
        if (o.b(this.f198167m, Boolean.TRUE)) {
            g gVar = this.edtSys;
            if (gVar != null) {
                gVar.n();
                return;
            }
            return;
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.n();
        }
    }

    @Override // d55.g
    public Context o() {
        if (o.b(this.f198167m, Boolean.TRUE)) {
            g gVar = this.edtSys;
            if (gVar != null) {
                return gVar.o();
            }
            return null;
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            return gVar2.o();
        }
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        this.sizeAnimController.d(z16, i16, i17, i18, i19);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        l lVar = this.sizeAnimController;
        oh5.l lVarF = lVar.f(i16, i17);
        if (lVarF != null) {
            setMeasuredDimension(((Number) lVarF.f319907d).intValue(), ((Number) lVarF.f319908e).intValue());
            return;
        }
        super.onMeasure(i16, i17);
        oh5.l lVarE = lVar.e(i16, i17);
        if (lVarE != null) {
            setMeasuredDimension(((Number) lVarE.f319907d).intValue(), ((Number) lVarE.f319908e).intValue());
        }
    }

    @Override // d55.g
    public void onPause() {
        if (o.b(this.f198167m, Boolean.TRUE)) {
            g gVar = this.edtSys;
            if (gVar != null) {
                gVar.onPause();
                return;
            }
            return;
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.onPause();
        }
    }

    @Override // d55.g
    public void p() {
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.p();
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.p();
        }
    }

    public final g q(String str, Context context, AttributeSet attributeSet) {
        try {
            Object objNewInstance = k.a(f198159p, str).newInstance(context, attributeSet);
            o.e(objNewInstance, "null cannot be cast to non-null type com.tencent.mm.ui.widget.cedit.api.IEditText");
            return (g) objNewInstance;
        } catch (Throwable th6) {
            boolean z16 = x8.f182599a;
            m2.e(this.f198169o, "getEdtByClass err1:%s", c4.c(th6));
            return new MMEditText(context, attributeSet);
        }
    }

    public final g r(String str, Context context, AttributeSet attributeSet, int i16) {
        try {
            Object objNewInstance = k.a(f198159p, str).newInstance(context, attributeSet, Integer.valueOf(i16));
            o.e(objNewInstance, "null cannot be cast to non-null type com.tencent.mm.ui.widget.cedit.api.IEditText");
            return (g) objNewInstance;
        } catch (Throwable th6) {
            boolean z16 = x8.f182599a;
            m2.e(this.f198169o, "getEdtByClass err2:%s", c4.c(th6));
            return new MMEditText(context, attributeSet, i16);
        }
    }

    @Override // android.view.View, d55.g
    public void removeOnLayoutChangeListener(View.OnLayoutChangeListener listener) {
        o.g(listener, "listener");
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.removeOnLayoutChangeListener(listener);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.removeOnLayoutChangeListener(listener);
        }
    }

    @Override // d55.g
    public void removeTextChangedListener(TextWatcher watcher) {
        o.g(watcher, "watcher");
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.removeTextChangedListener(watcher);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.removeTextChangedListener(watcher);
        }
    }

    public final void s(Context context, AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f261585o);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.edtSysClass = typedArrayObtainStyledAttributes.getString(1);
        this.edtCustomClass = typedArrayObtainStyledAttributes.getString(0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View, d55.g
    public void setAlpha(float f16) {
        g gVar = this.edtCustom;
        if (gVar != null) {
            gVar.setAlpha(f16);
        }
        g gVar2 = this.edtSys;
        if (gVar2 != null) {
            gVar2.setAlpha(f16);
        }
    }

    @Override // d55.g
    public void setBackListener(e1 listener) {
        o.g(listener, "listener");
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.setBackListener(listener);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.setBackListener(listener);
        }
    }

    @Override // d55.g
    public void setBreakStrategy(int i16) {
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.setBreakStrategy(i16);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.setBreakStrategy(i16);
        }
    }

    @Override // android.view.View, d55.g
    public void setContentDescription(CharSequence charSequence) {
        super.setContentDescription(charSequence);
        if (o.b(this.f198167m, Boolean.TRUE)) {
            g gVar = this.edtSys;
            if (gVar == null || gVar == null) {
                return;
            }
            gVar.setContentDescription(charSequence);
            return;
        }
        g gVar2 = this.edtCustom;
        if (gVar2 == null || gVar2 == null) {
            return;
        }
        gVar2.setContentDescription(charSequence);
    }

    @Override // d55.g
    public void setCustomSelectionActionModeCallback(ActionMode.Callback actionModeCallback) {
        o.g(actionModeCallback, "actionModeCallback");
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.setCustomSelectionActionModeCallback(actionModeCallback);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.setCustomSelectionActionModeCallback(actionModeCallback);
        }
    }

    public final void setDEF_EDT_CUSTOM_CLASS(String str) {
        o.g(str, "<set-?>");
        this.DEF_EDT_CUSTOM_CLASS = str;
    }

    public final void setDEF_EDT_SYS_CLASS(String str) {
        o.g(str, "<set-?>");
        this.DEF_EDT_SYS_CLASS = str;
    }

    public final void setEdtCustom(g gVar) {
        this.edtCustom = gVar;
    }

    public final void setEdtCustomClass(String str) {
        this.edtCustomClass = str;
    }

    public final void setEdtSys(g gVar) {
        this.edtSys = gVar;
    }

    public final void setEdtSysClass(String str) {
        this.edtSysClass = str;
    }

    @Override // d55.g
    public void setEnableSendBtn(boolean z16) {
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.setEnableSendBtn(z16);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.setEnableSendBtn(z16);
        }
    }

    @Override // d55.g
    public void setFilters(InputFilter[] filters) {
        o.g(filters, "filters");
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.setFilters(filters);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.setFilters(filters);
        }
    }

    @Override // d55.g
    public void setHint(CharSequence charSequence) {
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.setHint(charSequence);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 == null) {
            return;
        }
        gVar2.setHint(charSequence);
    }

    @Override // d55.g
    public void setImeOptions(int i16) {
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.setImeOptions(i16);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 == null) {
            return;
        }
        gVar2.setImeOptions(i16);
    }

    @Override // d55.g
    public void setImeSendImageCallback(d dVar) {
        g impl = getImpl();
        if (impl != null) {
            impl.setImeSendImageCallback(dVar);
        }
    }

    @Override // d55.g
    public void setInputType(int i16) {
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.setInputType(i16);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 == null) {
            return;
        }
        gVar2.setInputType(i16);
    }

    @Override // d55.g
    public void setKeyCodeEnterListener(i1 keyCodeEnterListener) {
        o.g(keyCodeEnterListener, "keyCodeEnterListener");
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.setKeyCodeEnterListener(keyCodeEnterListener);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.setKeyCodeEnterListener(keyCodeEnterListener);
        }
    }

    @Override // d55.g
    public void setMaxHeight(int i16) {
        g gVar = this.edtSys;
        if (gVar != null && gVar != null) {
            gVar.setMaxHeight(i16);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 == null || gVar2 == null) {
            return;
        }
        gVar2.setMaxHeight(i16);
    }

    @Override // d55.g
    public void setMaxLines(int i16) {
        g gVar = this.edtSys;
        if (gVar != null && gVar != null) {
            gVar.setMaxLines(i16);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 == null || gVar2 == null) {
            return;
        }
        gVar2.setMaxLines(i16);
    }

    @Override // android.view.View, d55.g
    public void setOnClickListener(View.OnClickListener onClickListener) {
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.setOnClickListener(onClickListener);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.setOnClickListener(onClickListener);
        }
    }

    @Override // android.view.View, d55.g
    public void setOnDragListener(View.OnDragListener onDragListener) {
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.setOnDragListener(onDragListener);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.setOnDragListener(onDragListener);
        }
    }

    @Override // android.view.View, d55.g
    public void setOnFocusChangeListener(View.OnFocusChangeListener l16) {
        o.g(l16, "l");
        g gVar = this.edtCustom;
        if (gVar != null) {
            gVar.setOnFocusChangeListener(l16);
        }
        g gVar2 = this.edtSys;
        if (gVar2 != null) {
            gVar2.setOnFocusChangeListener(l16);
        }
    }

    @Override // android.view.View, d55.g
    public void setOnKeyListener(View.OnKeyListener onKeyListener) {
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.setOnKeyListener(onKeyListener);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.setOnKeyListener(onKeyListener);
        }
    }

    @Override // android.view.View, d55.g
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        g gVar = this.edtCustom;
        if (gVar != null) {
            gVar.setOnLongClickListener(onLongClickListener);
        }
        g gVar2 = this.edtSys;
        if (gVar2 != null) {
            gVar2.setOnLongClickListener(onLongClickListener);
        }
    }

    @Override // android.view.View, d55.g
    public void setOnTouchListener(View.OnTouchListener l16) {
        o.g(l16, "l");
        g gVar = this.edtCustom;
        if (gVar != null) {
            gVar.setOnTouchListener(l16);
        }
        g gVar2 = this.edtSys;
        if (gVar2 != null) {
            gVar2.setOnTouchListener(l16);
        }
    }

    @Override // d55.g
    public void setPasterLen(int i16) {
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.setPasterLen(i16);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 == null) {
            return;
        }
        gVar2.setPasterLen(i16);
    }

    @Override // d55.g
    public void setSelection(int i16) {
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.setSelection(i16);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.setSelection(i16);
        }
    }

    @Override // d55.g
    public void setSelectionChangedListener(f fVar) {
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.setSelectionChangedListener(fVar);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.setSelectionChangedListener(fVar);
        }
    }

    @Override // d55.g
    public void setText(CharSequence charSequence) {
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.setText(charSequence);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.setText(charSequence);
        }
    }

    @Override // d55.g
    public void setTextColor(int i16) {
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.setTextColor(i16);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.setTextColor(i16);
        }
    }

    @Override // d55.g
    public void setTextCursorDrawable(Drawable drawable) {
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.setTextCursorDrawable(drawable);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.setTextCursorDrawable(drawable);
        }
    }

    @Override // d55.g
    public void setTextSize(int i16, float f16) {
        if (o.b(this.f198167m, Boolean.TRUE)) {
            g gVar = this.edtSys;
            if (gVar == null || gVar == null) {
                return;
            }
            gVar.setTextSize(i16, f16);
            return;
        }
        g gVar2 = this.edtCustom;
        if (gVar2 == null || gVar2 == null) {
            return;
        }
        gVar2.setTextSize(i16, f16);
    }

    @Override // android.view.View, d55.g
    public void setVisibility(int i16) {
        if (o.b(this.f198167m, Boolean.TRUE)) {
            g gVar = this.edtSys;
            if (gVar == null) {
                return;
            }
            gVar.setVisibility(i16);
            return;
        }
        g gVar2 = this.edtCustom;
        if (gVar2 == null) {
            return;
        }
        gVar2.setVisibility(i16);
    }

    @Override // d55.g
    public View view() {
        if (o.b(this.f198167m, Boolean.TRUE)) {
            g gVar = this.edtSys;
            if (gVar != null) {
                return gVar.view();
            }
            return null;
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            return gVar2.view();
        }
        return null;
    }

    @Override // d55.g
    public iw4.g getSizeAnimController() {
        return this.sizeAnimController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMFlexEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.DEF_EDT_SYS_CLASS = "com.tencent.mm.ui.widget.MMEditText";
        this.DEF_EDT_CUSTOM_CLASS = "com.tencent.mm.ui.widget.cedit.api.MMCustomEditText";
        this.edtSysClass = "com.tencent.mm.ui.widget.MMEditText";
        this.edtCustomClass = "com.tencent.mm.ui.widget.cedit.api.MMCustomEditText";
        this.sizeAnimController = new l(this);
        String str = "MicroMsg.MMFlexEditText@" + hashCode();
        this.f198169o = str;
        m2.j(str, "init with attrs", null);
        s(context, attributeSet);
        this.edtCustom = q(this.edtCustomClass, context, attributeSet);
        this.edtSys = q(this.edtSysClass, context, attributeSet);
        setPadding(0, 0, 0, 0);
        b(true);
        d55.l lVar = new d55.l(this);
        g gVar = this.edtSys;
        if (gVar != null) {
            gVar.addTextChangedListener(lVar);
        }
        g gVar2 = this.edtCustom;
        if (gVar2 != null) {
            gVar2.addTextChangedListener(lVar);
        }
    }
}
