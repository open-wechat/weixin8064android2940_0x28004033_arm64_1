package dl2;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class o implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f214858d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f214859e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f214860f;

    public o(Context context, BaseFinderFeed baseFinderFeed, di5.l lVar) {
        this.f214858d = context;
        this.f214859e = baseFinderFeed;
        this.f214860f = lVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        t.f214868a.e(this.f214858d, this.f214859e, this.f214860f);
    }
}
