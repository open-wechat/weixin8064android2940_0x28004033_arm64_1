package aa4;

import android.content.DialogInterface;
import com.tencent.mm.plugin.topstory.ui.widget.TopStoryCommentFloatDialog;

/* loaded from: classes9.dex */
public class x implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TopStoryCommentFloatDialog f2124d;

    public x(TopStoryCommentFloatDialog topStoryCommentFloatDialog) {
        this.f2124d = topStoryCommentFloatDialog;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f2124d.a();
    }
}
