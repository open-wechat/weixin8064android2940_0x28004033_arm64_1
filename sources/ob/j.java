package ob;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.TypedValue;
import com.robinhood.ticker.TickerView;

/* loaded from: classes12.dex */
public class j {

    /* renamed from: b */
    public int f317636b;

    /* renamed from: c */
    public float f317637c;

    /* renamed from: d */
    public float f317638d;

    /* renamed from: e */
    public float f317639e;

    /* renamed from: f */
    public String f317640f;

    /* renamed from: h */
    public float f317642h;

    /* renamed from: i */
    public int f317643i;

    /* renamed from: g */
    public int f317641g = -16777216;

    /* renamed from: a */
    public int f317635a = 8388611;

    public j(TickerView tickerView, Resources resources) {
        this.f317642h = TypedValue.applyDimension(2, 12.0f, resources.getDisplayMetrics());
    }

    public void a(TypedArray typedArray) {
        this.f317635a = typedArray.getInt(4, this.f317635a);
        this.f317636b = typedArray.getColor(6, this.f317636b);
        this.f317637c = typedArray.getFloat(7, this.f317637c);
        this.f317638d = typedArray.getFloat(8, this.f317638d);
        this.f317639e = typedArray.getFloat(9, this.f317639e);
        this.f317640f = typedArray.getString(5);
        this.f317641g = typedArray.getColor(3, this.f317641g);
        this.f317642h = typedArray.getDimension(1, this.f317642h);
        this.f317643i = typedArray.getInt(2, this.f317643i);
    }
}
