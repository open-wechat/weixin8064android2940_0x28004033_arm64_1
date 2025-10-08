package es0;

import com.tencent.mm.mj_template.album_template.widget.MusicV2State;
import java.util.List;

/* loaded from: classes6.dex */
public final class d1 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ MusicV2State f223379d;

    public d1(MusicV2State musicV2State) {
        this.f223379d = musicV2State;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        kotlin.jvm.internal.o.d((List) obj);
        if (!r1.isEmpty()) {
            this.f223379d.f65655e.invoke();
        }
    }
}
