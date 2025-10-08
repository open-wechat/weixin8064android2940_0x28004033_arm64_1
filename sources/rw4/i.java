package rw4;

import android.content.DialogInterface;
import com.tencent.mm.ui.applet.SecurityImage;

/* loaded from: classes12.dex */
public class i implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SecurityImage f350379d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnClickListener f350380e;

    public i(SecurityImage securityImage, DialogInterface.OnClickListener onClickListener) {
        this.f350379d = securityImage;
        this.f350380e = onClickListener;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f350379d.getClass();
        this.f350380e.onClick(dialogInterface, i16);
    }
}
