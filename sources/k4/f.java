package k4;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;

/* loaded from: classes12.dex */
public abstract class f extends c {

    /* renamed from: o */
    public final int f286099o;

    /* renamed from: p */
    public final int f286100p;

    /* renamed from: q */
    public final LayoutInflater f286101q;

    public f(Context context, int i16, Cursor cursor, boolean z16) {
        super(context, cursor, z16);
        this.f286100p = i16;
        this.f286099o = i16;
        this.f286101q = (LayoutInflater) context.getSystemService("layout_inflater");
    }
}
