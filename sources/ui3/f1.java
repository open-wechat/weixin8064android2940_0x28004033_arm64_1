package ui3;

import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.plugin.parent.RecordEditPhotoPluginLayout;

/* loaded from: classes3.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ RecordEditPhotoPluginLayout f373110d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(RecordEditPhotoPluginLayout recordEditPhotoPluginLayout) {
        super(0);
        this.f373110d = recordEditPhotoPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return (Button) this.f373110d.findViewById(R.id.d8n);
    }
}
