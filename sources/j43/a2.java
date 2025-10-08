package j43;

import android.graphics.Bitmap;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.masssend.ui.MassSendMsgUI;

/* loaded from: classes7.dex */
public class a2 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MassSendMsgUI f276649d;

    public a2(MassSendMsgUI massSendMsgUI) {
        this.f276649d = massSendMsgUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) throws Throwable {
        String strValueOf = String.valueOf(charSequence);
        int i19 = i18 + i16;
        String strSubstring = strValueOf.substring(i16, i19);
        MassSendMsgUI massSendMsgUI = this.f276649d;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = massSendMsgUI.f139776t;
        if ((g0Var != null && g0Var.isShowing()) || !com.tencent.mm.sdk.platformtools.y1.f(strSubstring)) {
            massSendMsgUI.f139774r = strValueOf;
            return;
        }
        Bitmap bitmapO = com.tencent.mm.sdk.platformtools.x.O(strSubstring, 300, 300, false);
        if (bitmapO == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MassSendMsgUI", "showAlert fail, bmp is null", null);
            return;
        }
        ImageView imageView = new ImageView(massSendMsgUI);
        imageView.setImageBitmap(bitmapO);
        int dimensionPixelSize = massSendMsgUI.getResources().getDimensionPixelSize(R.dimen.f36677hf);
        imageView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        MassSendMsgUI massSendMsgUI2 = this.f276649d;
        massSendMsgUI2.f139776t = tw4.e1.q(massSendMsgUI2, massSendMsgUI2.getString(R.string.f46856b63), imageView, massSendMsgUI.getString(R.string.f46478x1), massSendMsgUI.getString(R.string.f46319sg), new z1(this, strSubstring), null);
        String str = strValueOf.substring(0, i16) + strValueOf.substring(i19);
        massSendMsgUI.f139768i.K0(str, -1, false);
        massSendMsgUI.f139774r = str;
    }
}
