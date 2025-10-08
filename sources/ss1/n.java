package ss1;

import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.tinker.loader.shareutil.ShareConstants;

/* loaded from: classes6.dex */
public abstract class n {
    public static void a(ImageView imageView, String str) {
        if (imageView == null || x8.K0(str)) {
            return;
        }
        if (oj.C()) {
            str = str + "_dark";
        }
        imageView.setImageResource(imageView.getResources().getIdentifier(str, ShareConstants.DEXMODE_RAW, imageView.getContext().getPackageName()));
    }
}
