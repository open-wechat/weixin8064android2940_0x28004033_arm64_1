package fv1;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emojicapture.ui.editor.EditorItemContainer;

/* loaded from: classes10.dex */
public final class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorItemContainer f233832d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f233833e;

    public w(EditorItemContainer editorItemContainer, Context context) {
        this.f233832d = editorItemContainer;
        this.f233833e = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditorItemContainer editorItemContainer = this.f233832d;
        editorItemContainer.f93187h.a(editorItemContainer.getValidRect(), this.f233833e.getResources().getDimension(R.dimen.f37168vc));
    }
}
