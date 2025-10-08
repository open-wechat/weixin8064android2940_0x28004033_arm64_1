package u05;

import android.content.Context;
import android.widget.TextView;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f368919a;

    /* renamed from: b, reason: collision with root package name */
    public final float f368920b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f368921c;

    /* renamed from: d, reason: collision with root package name */
    public final a f368922d;

    public b(TextView mTextView, float f16, Context mContext) {
        o.g(mTextView, "mTextView");
        o.g(mContext, "mContext");
        this.f368919a = mTextView;
        this.f368920b = f16;
        this.f368921c = mContext;
        this.f368922d = new a(mTextView, 1);
    }
}
