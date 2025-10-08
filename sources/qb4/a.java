package qb4;

import com.tencent.mm.plugin.vlog.ui.LabelSlider;

/* loaded from: classes3.dex */
public final class a implements b {

    /* renamed from: a */
    public final /* synthetic */ LabelSlider f335237a;

    public a(LabelSlider labelSlider) {
        this.f335237a = labelSlider;
    }

    @Override // qb4.b
    public void a(int i16) {
        b callback = this.f335237a.getCallback();
        if (callback != null) {
            callback.a(i16);
        }
    }
}
