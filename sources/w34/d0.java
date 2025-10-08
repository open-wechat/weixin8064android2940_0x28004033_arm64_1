package w34;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.talkroom.ui.TalkRoomVolumeMeter;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class d0 extends SurfaceView implements SurfaceHolder.Callback {

    /* renamed from: d, reason: collision with root package name */
    public int f388827d;

    /* renamed from: e, reason: collision with root package name */
    public float f388828e;

    /* renamed from: f, reason: collision with root package name */
    public float f388829f;

    /* renamed from: g, reason: collision with root package name */
    public SurfaceHolder f388830g;

    /* renamed from: h, reason: collision with root package name */
    public Bitmap f388831h;

    /* renamed from: i, reason: collision with root package name */
    public Bitmap f388832i;

    /* renamed from: m, reason: collision with root package name */
    public Bitmap f388833m;

    /* renamed from: n, reason: collision with root package name */
    public Paint f388834n;

    /* renamed from: o, reason: collision with root package name */
    public Rect f388835o;

    /* renamed from: p, reason: collision with root package name */
    public int f388836p;

    /* renamed from: q, reason: collision with root package name */
    public int f388837q;

    /* renamed from: r, reason: collision with root package name */
    public e4 f388838r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f388839s;

    /* renamed from: t, reason: collision with root package name */
    public float f388840t;

    /* renamed from: u, reason: collision with root package name */
    public float f388841u;

    /* renamed from: v, reason: collision with root package name */
    public PaintFlagsDrawFilter f388842v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f388843w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f388844x;

    /* renamed from: y, reason: collision with root package name */
    public float[] f388845y;

    public d0(TalkRoomVolumeMeter talkRoomVolumeMeter, Context context) {
        super(context);
        this.f388827d = 100;
        this.f388828e = 0.0f;
        this.f388829f = 0.0f;
        this.f388839s = false;
        this.f388840t = 0.0f;
        this.f388841u = 0.0f;
        this.f388843w = false;
        this.f388844x = false;
        SurfaceHolder holder = getHolder();
        this.f388830g = holder;
        holder.addCallback(this);
        Paint paint = new Paint();
        this.f388834n = paint;
        paint.setAntiAlias(true);
        this.f388842v = new PaintFlagsDrawFilter(0, 3);
        this.f388838r = new e4(new c0(this), true);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i16, int i17, int i18) {
        this.f388829f = 0.0f;
        this.f388828e = i18 - (this.f388831h == null ? 190 : r2.getHeight());
        float f16 = this.f388829f;
        this.f388840t = f16;
        this.f388841u = f16;
        this.f388837q = i17;
        Bitmap bitmap = this.f388831h;
        this.f388836p = bitmap != null ? bitmap.getHeight() : 190;
        int i19 = (int) this.f388840t;
        this.f388835o = new Rect(0, i19, this.f388837q, this.f388836p + i19);
        this.f388839s = true;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        Resources resources = getResources();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(R.drawable.f38902bo3));
        arrayList.add(resources);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/talkroom/ui/TalkRoomVolumeMeter$FloatView", "surfaceCreated", "(Landroid/view/SurfaceHolder;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
        ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/talkroom/ui/TalkRoomVolumeMeter$FloatView", "surfaceCreated", "(Landroid/view/SurfaceHolder;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        this.f388831h = bitmapDecodeResource;
        Resources resources2 = getResources();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(R.drawable.f38901bo2));
        arrayList2.add(resources2);
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/plugin/talkroom/ui/TalkRoomVolumeMeter$FloatView", "surfaceCreated", "(Landroid/view/SurfaceHolder;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource2 = BitmapFactory.decodeResource((Resources) arrayList2.get(0), ((Integer) arrayList2.get(1)).intValue());
        ie0.a.e(obj2, bitmapDecodeResource2, "com/tencent/mm/plugin/talkroom/ui/TalkRoomVolumeMeter$FloatView", "surfaceCreated", "(Landroid/view/SurfaceHolder;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        this.f388833m = bitmapDecodeResource2;
        Resources resources3 = getResources();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Integer.valueOf(R.drawable.f38903bo4));
        arrayList3.add(resources3);
        Object obj3 = new Object();
        Collections.reverse(arrayList3);
        ie0.a.d(obj3, arrayList3.toArray(), "com/tencent/mm/plugin/talkroom/ui/TalkRoomVolumeMeter$FloatView", "surfaceCreated", "(Landroid/view/SurfaceHolder;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource3 = BitmapFactory.decodeResource((Resources) arrayList3.get(0), ((Integer) arrayList3.get(1)).intValue());
        ie0.a.e(obj3, bitmapDecodeResource3, "com/tencent/mm/plugin/talkroom/ui/TalkRoomVolumeMeter$FloatView", "surfaceCreated", "(Landroid/view/SurfaceHolder;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        this.f388832i = bitmapDecodeResource3;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f388839s = false;
        this.f388838r.d();
        Bitmap bitmap = this.f388831h;
        if (bitmap != null) {
            m2.j("MicroMsg.TalkRoomVoiceMeter", "bitmap recycle %s", bitmap.toString());
            this.f388831h.recycle();
            this.f388831h = null;
        }
        Bitmap bitmap2 = this.f388833m;
        if (bitmap2 != null) {
            m2.j("MicroMsg.TalkRoomVoiceMeter", "bitmap recycle %s", bitmap2.toString());
            this.f388833m.recycle();
            this.f388833m = null;
        }
        Bitmap bitmap3 = this.f388832i;
        if (bitmap3 != null) {
            m2.j("MicroMsg.TalkRoomVoiceMeter", "bitmap recycle %s", bitmap3.toString());
            this.f388832i.recycle();
            this.f388832i = null;
        }
    }
}
