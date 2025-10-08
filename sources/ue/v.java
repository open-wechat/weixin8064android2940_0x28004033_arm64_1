package ue;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes8.dex */
public class v implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f372551d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f372552e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f372553f;

    public v(Activity activity, String str, int i16) {
        this.f372551d = activity;
        this.f372552e = str;
        this.f372553f = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        s3.h.d(this.f372551d, new String[]{this.f372552e}, this.f372553f);
    }
}
