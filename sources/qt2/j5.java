package qt2;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.gallery.ui.SmartGalleryUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class j5 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SmartGalleryUI f339885d;

    public j5(SmartGalleryUI smartGalleryUI) {
        this.f339885d = smartGalleryUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) throws Throwable {
        String string = editable.toString();
        SmartGalleryUI smartGalleryUI = this.f339885d;
        smartGalleryUI.f130224m.f339777g = string;
        if (!x8.K0(string)) {
            SmartGalleryUI.K6(smartGalleryUI, string, false);
            return;
        }
        smartGalleryUI.f130229r = false;
        smartGalleryUI.f130219e.setAdapter(smartGalleryUI.f130221g);
        smartGalleryUI.f130219e.N(smartGalleryUI.f130231t);
        smartGalleryUI.f130221g.notifyDataSetChanged();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
