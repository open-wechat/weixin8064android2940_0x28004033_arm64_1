package hj3;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ImageView;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioSearchView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public final class o implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ EditorAudioSearchView f262217d;

    public o(EditorAudioSearchView editorAudioSearchView) {
        this.f262217d = editorAudioSearchView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int length = editable != null ? editable.length() : 0;
        EditorAudioSearchView editorAudioSearchView = this.f262217d;
        if (length <= 0) {
            ImageView imageView = editorAudioSearchView.f146717s;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            return;
        }
        ImageView imageView2 = editorAudioSearchView.f146717s;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        editorAudioSearchView.f146723y = editable != null ? editable.toString() : null;
        if (x8.K0(editorAudioSearchView.f146723y)) {
            return;
        }
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_music_search_direct_search_enabel, v55.y.RepairerConfig_Maas_DirectSearchEnable_Int, 1) == 1;
        m2.j("MicroMsg.XConfigUtil", "enableDirectSearch: " + z16, null);
        if (z16) {
            editorAudioSearchView.e();
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
