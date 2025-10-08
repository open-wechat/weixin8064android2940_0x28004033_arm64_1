package com.tencent.mapsdk.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.tencent.map.tools.Util;
import com.tencent.map.tools.net.NetManager;
import com.tencent.map.tools.net.NetResponse;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.hl;
import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptor;

/* loaded from: classes11.dex */
public final class fs implements BitmapDescriptor.BitmapFormator {

    /* renamed from: f */
    public String f30879f;

    /* renamed from: g */
    public a f30880g;

    /* renamed from: h */
    public Bitmap[] f30881h;

    /* renamed from: i */
    public final Context f30882i;

    /* renamed from: k */
    private final int f30884k;

    /* renamed from: l */
    private Bitmap f30885l;

    /* renamed from: m */
    private String f30886m;

    /* renamed from: o */
    private int f30888o;

    /* renamed from: p */
    private int f30889p;

    /* renamed from: q */
    private int f30890q;

    /* renamed from: r */
    private nc f30891r;

    /* renamed from: j */
    private final String f30883j = "marker_default.png";

    /* renamed from: a */
    public int f30874a = -1;

    /* renamed from: b */
    public String f30875b = "";

    /* renamed from: c */
    public String f30876c = "";

    /* renamed from: d */
    public String f30877d = "";

    /* renamed from: e */
    public float f30878e = -1.0f;

    /* renamed from: n */
    private int f30887n = 1;

    public static class a implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new Parcelable.Creator<a>() { // from class: com.tencent.mapsdk.internal.fs.a.1
            private static a a(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* bridge */ /* synthetic */ a[] newArray(int i16) {
                return new a[i16];
            }

            private static a[] a(int i16) {
                return new a[i16];
            }
        };

        /* renamed from: a */
        String f30892a;

        /* renamed from: b */
        int f30893b;

        /* renamed from: c */
        int f30894c;

        /* renamed from: d */
        public float f30895d;

        /* renamed from: e */
        public int f30896e;

        /* renamed from: f */
        public Typeface f30897f;

        /* renamed from: g */
        public float f30898g;

        /* renamed from: com.tencent.mapsdk.internal.fs$a$1 */
        public static class AnonymousClass1 implements Parcelable.Creator<a> {
            private static a a(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* bridge */ /* synthetic */ a[] newArray(int i16) {
                return new a[i16];
            }

            private static a[] a(int i16) {
                return new a[i16];
            }
        }

        public a(String str, int i16, int i17) {
            this.f30898g = 1.0f;
            this.f30892a = str;
            this.f30893b = i16;
            this.f30894c = i17;
        }

        private float a() {
            return this.f30898g;
        }

        private float b() {
            return this.f30895d;
        }

        private int c() {
            return this.f30896e;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            StringBuffer stringBuffer = new StringBuffer("FontText{text='");
            stringBuffer.append(this.f30892a);
            stringBuffer.append("', textSize=");
            stringBuffer.append(this.f30893b);
            stringBuffer.append(", textColor=");
            stringBuffer.append(this.f30894c);
            stringBuffer.append(", strokeWith=");
            stringBuffer.append(this.f30895d);
            stringBuffer.append(", strokeColor=");
            stringBuffer.append(this.f30896e);
            stringBuffer.append(", typeface=");
            stringBuffer.append(this.f30897f);
            stringBuffer.append(", scale=");
            stringBuffer.append(this.f30898g);
            stringBuffer.append('}');
            return stringBuffer.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i16) {
            parcel.writeString(this.f30892a);
            parcel.writeInt(this.f30893b);
            parcel.writeInt(this.f30894c);
            parcel.writeFloat(this.f30895d);
            parcel.writeInt(this.f30896e);
            parcel.writeFloat(this.f30898g);
        }

        private void a(float f16) {
            this.f30898g = f16;
        }

        private void b(float f16) {
            this.f30895d = f16;
        }

        private void a(int i16) {
            this.f30896e = i16;
        }

        private void a(Typeface typeface) {
            this.f30897f = typeface;
        }

        public a(Parcel parcel) {
            this.f30898g = 1.0f;
            this.f30892a = parcel.readString();
            this.f30893b = parcel.readInt();
            this.f30894c = parcel.readInt();
            this.f30895d = parcel.readFloat();
            this.f30896e = parcel.readInt();
            this.f30898g = parcel.readFloat();
        }
    }

    public fs(Context context, int i16) {
        this.f30882i = context;
        this.f30884k = i16;
    }

    private static String a(float f16) {
        if (f16 < 30.0f) {
            return "RED.png";
        }
        if (f16 >= 30.0f && f16 < 60.0f) {
            return "ORANGE.png";
        }
        if (f16 >= 60.0f && f16 < 120.0f) {
            return "YELLOW.png";
        }
        if (f16 >= 120.0f && f16 < 180.0f) {
            return "GREEN.png";
        }
        if (f16 >= 180.0f && f16 < 210.0f) {
            return "CYAN.png";
        }
        if (f16 >= 210.0f && f16 < 240.0f) {
            return "AZURE.png";
        }
        if (f16 >= 240.0f && f16 < 270.0f) {
            return "BLUE.png";
        }
        if (f16 >= 270.0f && f16 < 300.0f) {
            return "VIOLET.png";
        }
        if (f16 >= 300.0f && f16 < 330.0f) {
            return "MAGENTAV.png";
        }
        if (f16 >= 330.0f) {
            return "ROSE.png";
        }
        return null;
    }

    private static String b(Bitmap bitmap) {
        return hl.a(bitmap);
    }

    private BitmapDescriptor.BitmapFormator c(String str) {
        this.f30876c = str;
        return this;
    }

    private BitmapDescriptor.BitmapFormator d(String str) {
        this.f30877d = str;
        return this;
    }

    private BitmapDescriptor.BitmapFormator e(String str) {
        this.f30879f = str;
        return this;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptor.BitmapFormator
    public final int activeSize() {
        Bitmap[] bitmapArr = this.f30881h;
        return bitmapArr != null ? bitmapArr.length : this.f30885l != null ? 1 : 0;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptor.BitmapFormator
    public final Bitmap getBitmap(Context context) throws Throwable {
        Bitmap bitmap = this.f30885l;
        if (bitmap != null && this.f30886m != null && this.f30884k != 10) {
            return bitmap;
        }
        Bitmap bitmapA = null;
        if (context == null) {
            return null;
        }
        hl.a aVar = hl.f31209b;
        Bitmap bitmapA2 = aVar != null ? aVar.a(getBitmapId()) : null;
        if (bitmapA2 == null) {
            switch (this.f30884k) {
                case 1:
                    bitmapA = hl.a(context, this.f30874a);
                    break;
                case 2:
                    bitmapA = hl.c(context, this.f30875b);
                    if (bitmapA == null && (bitmapA = hl.b(context, this.f30875b)) != null && !this.f30875b.equals(fy.f30946i)) {
                        bitmapA = hl.b(bitmapA);
                        break;
                    }
                    break;
                case 3:
                    bitmapA = hl.a(context, this.f30876c);
                    break;
                case 4:
                    bitmapA = hl.a(this.f30877d);
                    break;
                case 5:
                    bitmapA = hl.b(context, "marker_default.png");
                    break;
                case 6:
                    String strA = a(this.f30878e);
                    if (strA != null) {
                        bitmapA = hl.b(context, strA);
                        break;
                    }
                    break;
                case 7:
                    bitmapA = this.f30885l;
                    break;
                case 8:
                    if (!TextUtils.isEmpty(this.f30879f)) {
                        bitmapA = a(this.f30879f);
                        break;
                    }
                    break;
                case 9:
                    a aVar2 = this.f30880g;
                    if (aVar2 != null) {
                        if (this.f30891r == null) {
                            this.f30891r = new nc(context);
                        }
                        nc ncVar = this.f30891r;
                        ncVar.setText(aVar2.f30892a);
                        ncVar.setTextSize(0, aVar2.f30893b * aVar2.f30898g);
                        ncVar.setTextColor(aVar2.f30894c);
                        ncVar.setStrokeColor(aVar2.f30896e);
                        ncVar.setStrokeWidth(aVar2.f30895d * aVar2.f30898g);
                        ncVar.setTypeface(aVar2.f30897f);
                        bitmapA = hl.a(ncVar);
                        break;
                    }
                    break;
                case 10:
                    Bitmap[] bitmapArr = this.f30881h;
                    if (bitmapArr != null) {
                        int length = bitmapArr.length;
                        int i16 = this.f30890q;
                        if (length > i16 && i16 >= 0) {
                            bitmapA = bitmapArr[i16];
                            break;
                        }
                    }
                    break;
            }
            hl.a aVar3 = hl.f31209b;
            if (aVar3 != null && bitmapA != null) {
                aVar3.a(getBitmapId(), bitmapA);
            }
            bitmapA2 = bitmapA;
        }
        if (bitmapA2 != null) {
            this.f30888o = bitmapA2.getWidth();
            this.f30889p = bitmapA2.getHeight();
            this.f30885l = bitmapA2;
        }
        return bitmapA2;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptor.BitmapFormator
    public final String getBitmapId() {
        Bitmap bitmap;
        String str;
        StringBuilder sb6 = new StringBuilder();
        if (TextUtils.isEmpty(this.f30886m) || this.f30884k == 10) {
            switch (this.f30884k) {
                case 1:
                    this.f30886m = "res_" + this.f30874a;
                    break;
                case 2:
                    this.f30886m = "asset_" + this.f30875b;
                    break;
                case 3:
                    this.f30886m = "file_" + this.f30876c;
                    break;
                case 4:
                    this.f30886m = "path_" + this.f30877d;
                    break;
                case 5:
                    this.f30886m = "asset_marker_default.png";
                    break;
                case 6:
                    String strA = a(this.f30878e);
                    if (strA != null) {
                        this.f30886m = "asset_".concat(strA);
                        break;
                    }
                    break;
                case 7:
                    Bitmap bitmap2 = this.f30885l;
                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                        this.f30886m = "bitmap_" + hl.a(this.f30885l);
                        break;
                    }
                    break;
                case 8:
                    if (!TextUtils.isEmpty(this.f30879f)) {
                        this.f30886m = "url_" + Util.getMD5String(this.f30879f);
                        break;
                    }
                    break;
                case 9:
                    if (this.f30880g != null) {
                        this.f30886m = "fonttext_" + Util.getMD5String(this.f30880g.toString());
                        break;
                    }
                    break;
                case 10:
                    Bitmap[] bitmapArr = this.f30881h;
                    if (bitmapArr != null) {
                        int length = bitmapArr.length;
                        int i16 = this.f30890q;
                        if (length > i16 && i16 >= 0 && (bitmap = bitmapArr[i16]) != null && !bitmap.isRecycled()) {
                            this.f30886m = "bitmaps_" + hl.a(bitmap);
                            break;
                        }
                    }
                    break;
            }
        }
        sb6.append(this.f30886m);
        if (this.f30887n <= 1) {
            str = "";
        } else {
            str = "@" + this.f30887n + "x";
        }
        sb6.append(str);
        return sb6.toString();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptor.BitmapFormator
    public final int getFormateType() {
        return this.f30884k;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptor.BitmapFormator
    public final int getHeight() throws Throwable {
        getBitmap(this.f30882i);
        return this.f30889p;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptor.BitmapFormator
    public final int getWidth() throws Throwable {
        getBitmap(this.f30882i);
        return this.f30888o;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptor.BitmapFormator
    public final int nextActiveIndex() {
        Bitmap[] bitmapArr = this.f30881h;
        if (bitmapArr == null || bitmapArr.length <= 1) {
            this.f30890q = 0;
        } else {
            int i16 = this.f30890q + 1;
            this.f30890q = i16;
            this.f30890q = i16 % bitmapArr.length;
        }
        return this.f30890q;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptor.BitmapFormator
    public final void recycle() {
        LogUtil.b(kx.f31656s, "remove on format recycle");
        if (hl.f31209b.b(getBitmapId())) {
            kt.a(this.f30881h);
            kt.a(this.f30885l);
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptor.BitmapFormator
    public final void setScale(int i16) {
        this.f30887n = i16;
    }

    private String a() {
        if (this.f30887n <= 1) {
            return "";
        }
        return "@" + this.f30887n + "x";
    }

    private String b() {
        Bitmap bitmap;
        if (!TextUtils.isEmpty(this.f30886m) && this.f30884k != 10) {
            return this.f30886m;
        }
        switch (this.f30884k) {
            case 1:
                this.f30886m = "res_" + this.f30874a;
                break;
            case 2:
                this.f30886m = "asset_" + this.f30875b;
                break;
            case 3:
                this.f30886m = "file_" + this.f30876c;
                break;
            case 4:
                this.f30886m = "path_" + this.f30877d;
                break;
            case 5:
                this.f30886m = "asset_marker_default.png";
                break;
            case 6:
                String strA = a(this.f30878e);
                if (strA != null) {
                    this.f30886m = "asset_".concat(strA);
                    break;
                }
                break;
            case 7:
                Bitmap bitmap2 = this.f30885l;
                if (bitmap2 != null && !bitmap2.isRecycled()) {
                    this.f30886m = "bitmap_" + hl.a(this.f30885l);
                    break;
                }
                break;
            case 8:
                if (!TextUtils.isEmpty(this.f30879f)) {
                    this.f30886m = "url_" + Util.getMD5String(this.f30879f);
                    break;
                }
                break;
            case 9:
                if (this.f30880g != null) {
                    this.f30886m = "fonttext_" + Util.getMD5String(this.f30880g.toString());
                    break;
                }
                break;
            case 10:
                Bitmap[] bitmapArr = this.f30881h;
                if (bitmapArr != null) {
                    int length = bitmapArr.length;
                    int i16 = this.f30890q;
                    if (length > i16 && i16 >= 0 && (bitmap = bitmapArr[i16]) != null && !bitmap.isRecycled()) {
                        this.f30886m = "bitmaps_" + hl.a(bitmap);
                        break;
                    }
                }
                break;
        }
        return this.f30886m;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private Bitmap a(Context context, int i16) throws Throwable {
        switch (i16) {
            case 1:
                return hl.a(context, this.f30874a);
            case 2:
                Bitmap bitmapC = hl.c(context, this.f30875b);
                if (bitmapC != null) {
                    return bitmapC;
                }
                Bitmap bitmapB = hl.b(context, this.f30875b);
                return (bitmapB == null || this.f30875b.equals(fy.f30946i)) ? bitmapB : hl.b(bitmapB);
            case 3:
                return hl.a(context, this.f30876c);
            case 4:
                return hl.a(this.f30877d);
            case 5:
                return hl.b(context, "marker_default.png");
            case 6:
                String strA = a(this.f30878e);
                if (strA != null) {
                    return hl.b(context, strA);
                }
                return null;
            case 7:
                return this.f30885l;
            case 8:
                if (!TextUtils.isEmpty(this.f30879f)) {
                    return a(this.f30879f);
                }
                return null;
            case 9:
                a aVar = this.f30880g;
                if (aVar != null) {
                    if (this.f30891r == null) {
                        this.f30891r = new nc(context);
                    }
                    nc ncVar = this.f30891r;
                    ncVar.setText(aVar.f30892a);
                    ncVar.setTextSize(0, aVar.f30893b * aVar.f30898g);
                    ncVar.setTextColor(aVar.f30894c);
                    ncVar.setStrokeColor(aVar.f30896e);
                    ncVar.setStrokeWidth(aVar.f30895d * aVar.f30898g);
                    ncVar.setTypeface(aVar.f30897f);
                    return hl.a(ncVar);
                }
                return null;
            case 10:
                Bitmap[] bitmapArr = this.f30881h;
                if (bitmapArr != null) {
                    int length = bitmapArr.length;
                    int i17 = this.f30890q;
                    if (length > i17 && i17 >= 0) {
                        return bitmapArr[i17];
                    }
                }
                return null;
            default:
                return null;
        }
    }

    private Bitmap a(Context context, a aVar) {
        if (this.f30891r == null) {
            this.f30891r = new nc(context);
        }
        nc ncVar = this.f30891r;
        ncVar.setText(aVar.f30892a);
        ncVar.setTextSize(0, aVar.f30893b * aVar.f30898g);
        ncVar.setTextColor(aVar.f30894c);
        ncVar.setStrokeColor(aVar.f30896e);
        ncVar.setStrokeWidth(aVar.f30895d * aVar.f30898g);
        ncVar.setTypeface(aVar.f30897f);
        return hl.a(ncVar);
    }

    private BitmapDescriptor.BitmapFormator b(String str) {
        this.f30875b = str;
        return this;
    }

    private BitmapDescriptor.BitmapFormator b(float f16) {
        this.f30878e = f16;
        return this;
    }

    private static Bitmap a(String str) {
        NetResponse netResponseDoGet = NetManager.getInstance().builder().url(str).doGet();
        if (netResponseDoGet != null && netResponseDoGet.available()) {
            try {
                byte[] bArr = netResponseDoGet.data;
                return BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
            } catch (OutOfMemoryError unused) {
                System.gc();
                try {
                    byte[] bArr2 = netResponseDoGet.data;
                    return BitmapFactory.decodeByteArray(bArr2, 0, bArr2.length);
                } catch (OutOfMemoryError unused2) {
                }
            }
        }
        return null;
    }

    private BitmapDescriptor.BitmapFormator a(int i16) {
        this.f30874a = i16;
        return this;
    }

    public final BitmapDescriptor.BitmapFormator a(Bitmap bitmap) throws Throwable {
        this.f30885l = bitmap;
        getBitmap(this.f30882i);
        return this;
    }

    private BitmapDescriptor.BitmapFormator a(a aVar) {
        this.f30880g = aVar;
        return this;
    }

    private void a(Bitmap[] bitmapArr) throws Throwable {
        this.f30881h = bitmapArr;
        getBitmap(this.f30882i);
    }
}
