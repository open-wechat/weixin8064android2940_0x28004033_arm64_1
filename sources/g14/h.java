package g14;

import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes13.dex */
public class h implements DialogInterface.OnShowListener {

    /* renamed from: d */
    public final /* synthetic */ m f235119d;

    public h(m mVar) {
        this.f235119d = mVar;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        this.f235119d.f235127l.g(-2).setTextColor(a3.f181960a.getResources().getColor(R.color.gv));
    }
}
