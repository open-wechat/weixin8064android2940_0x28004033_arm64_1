package ko1;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanAllMessagesUI;

/* loaded from: classes.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f291821d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CleanAllMessagesUI f291822e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f291823f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f291824g;

    public a0(TextView textView, CleanAllMessagesUI cleanAllMessagesUI, int i16, int i17) {
        this.f291821d = textView;
        this.f291822e = cleanAllMessagesUI;
        this.f291823f = i16;
        this.f291824g = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f291821d.setText(this.f291822e.getString(R.string.a_y, Integer.valueOf((this.f291823f * 100) / this.f291824g)));
    }
}
