package com.tencent.mm.plugin.recordvideo.ui.editor;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorAudioView f146850d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f146851e;

    public a(EditorAudioView editorAudioView, Context context) {
        this.f146850d = editorAudioView;
        this.f146851e = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EditorAudioView editorAudioView = this.f146850d;
        editorAudioView.setMuteOrigin(!editorAudioView.getMuteOrigin());
        EditorAudioView.a callback = editorAudioView.getCallback();
        if (callback != null) {
            callback.g(editorAudioView.getMuteOrigin());
        }
        boolean muteOrigin = editorAudioView.getMuteOrigin();
        Context context = this.f146851e;
        if (muteOrigin) {
            editorAudioView.f146729o.setImageDrawable(gk.e(context, R.raw.ui_rescoures_checkbox_unselected, -1));
            editorAudioView.j(editorAudioView.f146733r, R.id.f39512nk, R.string.f45916ge);
        } else {
            editorAudioView.f146729o.setImageDrawable(gk.e(context, editorAudioView.E, editorAudioView.F));
            editorAudioView.j(editorAudioView.f146733r, R.id.f39512nk, R.string.f45917gf);
        }
        editorAudioView.f146733r.setTag(R.id.e7_, Boolean.valueOf(!editorAudioView.getMuteOrigin()));
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorAudioView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
