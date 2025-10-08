package jc4;

import com.tencent.mm.plugin.vlog.ui.video.EditorVideoCompositionPluginLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final /* synthetic */ class j extends kotlin.jvm.internal.m implements di5.l {
    public j(Object obj) {
        super(1, obj, EditorVideoCompositionPluginLayout.class, "getCurrentVideoPath", "getCurrentVideoPath(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return EditorVideoCompositionPluginLayout.y((EditorVideoCompositionPluginLayout) this.receiver, (Continuation) obj);
    }
}
