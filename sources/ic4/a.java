package ic4;

import android.view.GestureDetector;
import com.tencent.mm.plugin.vlog.ui.timelineeditor.view.TimelineEditorDragRectView;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TimelineEditorDragRectView f269270d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(TimelineEditorDragRectView timelineEditorDragRectView) {
        super(0);
        this.f269270d = timelineEditorDragRectView;
    }

    @Override // di5.a
    public Object invoke() {
        TimelineEditorDragRectView timelineEditorDragRectView = this.f269270d;
        return new GestureDetector(timelineEditorDragRectView.getContext(), timelineEditorDragRectView);
    }
}
