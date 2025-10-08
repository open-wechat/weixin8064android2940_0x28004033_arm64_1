package rq0;

import android.content.DialogInterface;
import com.tencent.maas.moviecomposing.segments.Segment;

/* loaded from: classes6.dex */
public final class m implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f348130d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Segment f348131e;

    public m(di5.l lVar, Segment segment) {
        this.f348130d = lVar;
        this.f348131e = segment;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        this.f348130d.invoke(this.f348131e);
    }
}
