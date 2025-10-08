package uc4;

import android.view.View;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;
import com.tencent.mm.plugin.recordvideo.ui.editor.view.TextColorSelector;

/* loaded from: classes7.dex */
public final class n {

    /* renamed from: h */
    public static final int[] f372130h = {-1, -16777216, -707825, -17592, -16535286, -15172610, -7054596};

    /* renamed from: a */
    public final EditorPanelHolder f372131a;

    /* renamed from: b */
    public final oh5.g f372132b;

    /* renamed from: c */
    public final oh5.g f372133c;

    /* renamed from: d */
    public final oh5.g f372134d;

    /* renamed from: e */
    public final oh5.g f372135e;

    /* renamed from: f */
    public boolean f372136f;

    /* renamed from: g */
    public f f372137g;

    public n(EditorPanelHolder holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        this.f372131a = holder;
        this.f372132b = oh5.h.a(new l(this));
        this.f372133c = oh5.h.a(new k(this));
        this.f372134d = oh5.h.a(new m(this));
        this.f372135e = oh5.h.a(new j(this));
    }

    public final TextColorSelector a() {
        return (TextColorSelector) ((oh5.n) this.f372133c).getValue();
    }

    public final View b() {
        return (View) ((oh5.n) this.f372132b).getValue();
    }
}
