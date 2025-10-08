package ut1;

import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorEditableText;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorTextColorView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ph5.x0;

/* loaded from: classes10.dex */
public final class c0 {

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f375571i = {-1, -16777216, -372399, -15616, -16268960, -15683841, -10197008};

    /* renamed from: a, reason: collision with root package name */
    public EmojiEditorEditableText f375572a;

    /* renamed from: b, reason: collision with root package name */
    public LinearLayout f375573b;

    /* renamed from: c, reason: collision with root package name */
    public ImageView f375574c;

    /* renamed from: d, reason: collision with root package name */
    public int f375575d = ph5.z.I(f375571i);

    /* renamed from: e, reason: collision with root package name */
    public final List f375576e;

    /* renamed from: f, reason: collision with root package name */
    public x f375577f;

    /* renamed from: g, reason: collision with root package name */
    public t f375578g;

    /* renamed from: h, reason: collision with root package name */
    public di5.l f375579h;

    public c0() {
        w wVar = w.f375629a;
        this.f375576e = ph5.c0.i(wVar, v.f375628a, u.f375627a);
        this.f375577f = wVar;
    }

    public final void a(t tVar) {
        x xVar;
        String str;
        m2.j("MicroMsg.VideoEmojiTextInputViewController", "active, decoration: " + tVar, null);
        this.f375578g = tVar;
        if (tVar == null || (xVar = tVar.f375619b) == null) {
            xVar = w.f375629a;
        }
        this.f375577f = xVar;
        this.f375575d = tVar != null ? tVar.f375620c : this.f375575d;
        EmojiEditorEditableText emojiEditorEditableText = this.f375572a;
        if (emojiEditorEditableText == null) {
            kotlin.jvm.internal.o.o("editableText");
            throw null;
        }
        if (tVar == null || (str = tVar.f375618a) == null) {
            str = "";
        }
        emojiEditorEditableText.setText(str);
        x xVar2 = this.f375577f;
        EmojiEditorEditableText emojiEditorEditableText2 = this.f375572a;
        if (emojiEditorEditableText2 == null) {
            kotlin.jvm.internal.o.o("editableText");
            throw null;
        }
        xVar2.a(emojiEditorEditableText2, this.f375575d);
        EmojiEditorEditableText emojiEditorEditableText3 = this.f375572a;
        if (emojiEditorEditableText3 == null) {
            kotlin.jvm.internal.o.o("editableText");
            throw null;
        }
        emojiEditorEditableText3.requestFocus();
        EmojiEditorEditableText emojiEditorEditableText4 = this.f375572a;
        if (emojiEditorEditableText4 == null) {
            kotlin.jvm.internal.o.o("editableText");
            throw null;
        }
        Object systemService = emojiEditorEditableText4.getContext().getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        EmojiEditorEditableText emojiEditorEditableText5 = this.f375572a;
        if (emojiEditorEditableText5 != null) {
            inputMethodManager.showSoftInput(emojiEditorEditableText5, 0);
        } else {
            kotlin.jvm.internal.o.o("editableText");
            throw null;
        }
    }

    public final void b() {
        LinearLayout linearLayout = this.f375573b;
        if (linearLayout == null) {
            kotlin.jvm.internal.o.o("colorSelector");
            throw null;
        }
        ji5.k kVarL = ji5.p.l(0, linearLayout.getChildCount());
        LinearLayout linearLayout2 = this.f375573b;
        if (linearLayout2 == null) {
            kotlin.jvm.internal.o.o("colorSelector");
            throw null;
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(kVarL, 10));
        Iterator it = kVarL.iterator();
        while (it.hasNext()) {
            arrayList.add(linearLayout2.getChildAt(((x0) it).b()));
        }
        for (EmojiEditorTextColorView emojiEditorTextColorView : ph5.j0.G(arrayList, EmojiEditorTextColorView.class)) {
            emojiEditorTextColorView.setSelected(this.f375575d == emojiEditorTextColorView.getColor());
        }
    }
}
