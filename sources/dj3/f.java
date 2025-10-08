package dj3;

import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public abstract class f extends h3 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(m mVar, View itemView) {
        super(itemView);
        o.g(itemView, "itemView");
        itemView.setOnClickListener(new e(this, mVar, itemView));
    }

    public void h(int i16, AudioCacheInfo info) {
        o.g(info, "info");
    }
}
