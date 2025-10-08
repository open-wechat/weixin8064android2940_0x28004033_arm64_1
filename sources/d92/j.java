package d92;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.nk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final Context f209223a;

    /* renamed from: b, reason: collision with root package name */
    public final List f209224b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f209225c;

    /* renamed from: d, reason: collision with root package name */
    public final Map f209226d;

    /* renamed from: e, reason: collision with root package name */
    public final float f209227e;

    /* renamed from: f, reason: collision with root package name */
    public final float f209228f;

    /* renamed from: g, reason: collision with root package name */
    public final List f209229g;

    /* renamed from: h, reason: collision with root package name */
    public a f209230h;

    /* renamed from: i, reason: collision with root package name */
    public final Paint f209231i;

    /* renamed from: j, reason: collision with root package name */
    public final Paint f209232j;

    /* renamed from: k, reason: collision with root package name */
    public final float f209233k;

    /* renamed from: l, reason: collision with root package name */
    public int f209234l;

    /* renamed from: m, reason: collision with root package name */
    public final Rect f209235m;

    /* renamed from: n, reason: collision with root package name */
    public int f209236n;

    /* renamed from: o, reason: collision with root package name */
    public final float f209237o;

    /* renamed from: p, reason: collision with root package name */
    public final float f209238p;

    /* renamed from: q, reason: collision with root package name */
    public final int f209239q;

    /* renamed from: r, reason: collision with root package name */
    public int f209240r;

    public j(Context context) {
        o.g(context, "context");
        this.f209223a = context;
        this.f209224b = Collections.synchronizedList(new LinkedList());
        this.f209225c = new LinkedHashMap();
        this.f209226d = new LinkedHashMap();
        float fA = a(4.0f);
        this.f209227e = fA;
        this.f209228f = a(4.0f);
        this.f209229g = new ArrayList();
        Paint paint = new Paint();
        paint.setColor(Color.parseColor("#4DFFFFFF"));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(fA);
        paint.setAntiAlias(true);
        this.f209231i = paint;
        Paint paint2 = new Paint();
        paint2.setColor(Color.parseColor("#17ABFE"));
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(fA);
        paint2.setAntiAlias(true);
        this.f209232j = paint2;
        this.f209233k = a(100.0f) / 1000.0f;
        this.f209235m = new Rect();
        this.f209236n = nk.b(a3.f181960a).x;
        this.f209237o = a(48.0f);
        a(40.0f);
        a(40.0f);
        this.f209238p = 0.1f;
        this.f209239q = 100;
    }

    public final float a(float f16) {
        return is4.a.a(this.f209223a, f16);
    }
}
