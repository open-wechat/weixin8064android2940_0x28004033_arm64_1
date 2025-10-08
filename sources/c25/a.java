package c25;

import a53.m;
import a53.q;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.chatting.gallery.ImageGalleryUI;
import java.io.IOException;
import k43.k;
import kotlin.jvm.internal.o;
import l43.p;
import q43.f;

/* loaded from: classes3.dex */
public final class a extends k implements m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // a53.m
    public void E2(l43.k info, p apiCenter, q type) {
        View viewFindViewById;
        o.g(info, "info");
        o.g(apiCenter, "apiCenter");
        o.g(type, "type");
        int iOrdinal = type.ordinal();
        int i16 = iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 9 ? -1 : R.id.dgu : R.id.d2y : R.id.ozx;
        if (getActivity().isDestroyed() || getActivity().isFinishing()) {
            m2.e("ChatMenuComponent", "performMenuClick " + type.f1259d + " error, activity is not valid", null);
            return;
        }
        if (i16 == -1 || (viewFindViewById = getActivity().findViewById(i16)) == null) {
            return;
        }
        viewFindViewById.performClick();
    }

    @Override // a53.m
    public void L(l43.k info, p apiCenter) throws Resources.NotFoundException, PackageManager.NameNotFoundException, IOException {
        String strC;
        o.g(info, "info");
        o.g(apiCenter, "apiCenter");
        if (getActivity().isDestroyed() || getActivity().isFinishing()) {
            m2.e("ChatMenuComponent", "showMenu error, activity is not valid", null);
            return;
        }
        View viewFindViewById = getActivity().findViewById(R.id.spo);
        if (viewFindViewById != null) {
            viewFindViewById.performClick();
        }
        f fVarE = info.e();
        if (fVarE == null || (strC = fVarE.c()) == null) {
            strC = "";
        }
        AppCompatActivity activity = getActivity();
        ImageGalleryUI imageGalleryUI = activity instanceof ImageGalleryUI ? (ImageGalleryUI) activity : null;
        if (imageGalleryUI != null) {
            imageGalleryUI.o9(strC);
        }
    }
}
