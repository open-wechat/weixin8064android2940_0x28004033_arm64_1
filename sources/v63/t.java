package v63;

import android.graphics.Point;
import android.hardware.Camera;
import android.util.Size;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes13.dex */
public abstract class t {
    public static Point a(ArrayList arrayList, Point point, boolean z16, int i16) {
        int i17;
        int i18 = point.x;
        int i19 = point.y * i16;
        if (i19 % i18 != 0) {
            return null;
        }
        int i26 = i19 / i18;
        if (z16) {
            int i27 = i16 ^ i26;
            i26 ^= i27;
            i17 = i27 ^ i26;
        } else {
            i17 = i16;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Camera.Size size = (Camera.Size) it.next();
            int i28 = size.width;
            if (i28 == i17 && size.height == i26) {
                m2.j("MicroMsg.MMSightCameraInfo", "findEqualsPrewViewSize FindBestSize %d %d", Integer.valueOf(i17), Integer.valueOf(i26));
                return new Point(i17, i26);
            }
            if (Math.min(i28, size.height) < i16) {
                break;
            }
        }
        return null;
    }

    public static Point b(Size[] sizeArr, Point point, boolean z16, int i16) {
        int i17;
        int i18 = point.x;
        int i19 = point.y * i16;
        if (i19 % i18 != 0) {
            return null;
        }
        int i26 = i19 / i18;
        if (z16) {
            int i27 = i16 ^ i26;
            i26 ^= i27;
            i17 = i27 ^ i26;
        } else {
            i17 = i16;
        }
        for (Size size : sizeArr) {
            if (size.getWidth() == i17 && size.getHeight() == i26) {
                m2.j("MicroMsg.MMSightCameraInfo", "findEqualsPrewViewSize FindBestSize %d %d", Integer.valueOf(i17), Integer.valueOf(i26));
                return new Point(i17, i26);
            }
            if (Math.min(size.getWidth(), size.getHeight()) < i16) {
                return null;
            }
        }
        return null;
    }

    public static s c(Size[] sizeArr, Point point, int i16, boolean z16) {
        Point point2 = null;
        Arrays.sort(sizeArr, new q(null));
        m2.j("MicroMsg.MMSightCameraInfo", "findPreviewSizeWithoutCrop supportedPreviewSizes: %s", s63.d.t(sizeArr));
        int i17 = point.x;
        m2.j("MicroMsg.MMSightCameraInfo", "screen.x: %d, screen.y: %d, ratio: %f, upperBoundPrewView: %s ", Integer.valueOf(i17), Integer.valueOf(point.y), Float.valueOf(i17 / point.y), Integer.valueOf(i16));
        x8.w(a3.f181960a);
        s sVar = new s();
        int i18 = ((int) (i16 * 1.05f)) + 64;
        int length = sizeArr.length;
        int i19 = 0;
        while (true) {
            if (i19 >= length) {
                break;
            }
            Size size = sizeArr[i19];
            if (size.getHeight() <= i18 && size.getWidth() <= 2000) {
                point2 = new Point();
                point2.x = size.getWidth();
                point2.y = size.getHeight();
                break;
            }
            i19++;
        }
        m2.j("MicroMsg.MMSightCameraInfo", "preViewPoint: %s ", point2);
        sVar.f379430e = new Point(point2.x, point2.y);
        sVar.f379429d = new Point(point2.x, point2.y);
        sVar.f379431f = s63.d.e(point, point2, z16, true);
        Point point3 = new Point(point2.x, point2.y);
        sVar.f379426a = point3;
        sVar.f379427b = point2;
        sVar.f379428c = s63.d.e(point, point3, z16, true);
        m2.j("MicroMsg.MMSightCameraInfo", "find bestPreviewSize  %s -> %s ", point3, point2);
        return sVar;
    }

    public static s d(Size[] sizeArr, Point point, int i16, boolean z16) {
        Point point2 = null;
        Arrays.sort(sizeArr, new q(null));
        m2.j("MicroMsg.MMSightCameraInfo", "findPreviewSizeWithoutCrop isRotate: %b, supportedPreviewSizes: %s", Boolean.valueOf(z16), s63.d.t(sizeArr));
        int i17 = point.x;
        float f16 = i17 / point.y;
        m2.j("MicroMsg.MMSightCameraInfo", "screen.x: %d, screen.y: %d, ratio: %f, upperBoundPrewView: %s ", Integer.valueOf(i17), Integer.valueOf(point.y), Float.valueOf(f16), Integer.valueOf(i16));
        x8.w(a3.f181960a);
        s sVar = new s();
        int i18 = ((int) (i16 * 1.05f)) + 64;
        int length = sizeArr.length;
        int i19 = 0;
        int i26 = 0;
        while (true) {
            if (i26 >= length) {
                break;
            }
            Size size = sizeArr[i26];
            float height = size.getHeight() / size.getWidth();
            if (size.getHeight() <= i18 && size.getWidth() <= 2000 && height == f16) {
                point2 = new Point();
                point2.x = size.getWidth();
                point2.y = size.getHeight();
                break;
            }
            i26++;
        }
        if (point2 == null) {
            int length2 = sizeArr.length;
            while (true) {
                if (i19 >= length2) {
                    break;
                }
                Size size2 = sizeArr[i19];
                if (size2.getHeight() > i18 || size2.getWidth() > 2000) {
                    i19++;
                } else if (point2 == null) {
                    point2 = new Point();
                    point2.x = size2.getWidth();
                    point2.y = size2.getHeight();
                }
            }
        }
        m2.j("MicroMsg.MMSightCameraInfo", "preViewPoint: %s ", point2);
        sVar.f379430e = new Point(point2.x, point2.y);
        sVar.f379429d = new Point(point2.x, point2.y);
        sVar.f379431f = s63.d.e(point, point2, z16, true);
        Point point3 = new Point(point2.x, point2.y);
        sVar.f379426a = point3;
        sVar.f379427b = point2;
        sVar.f379428c = s63.d.e(point, point3, z16, true);
        m2.j("MicroMsg.MMSightCameraInfo", "find bestPreviewSize  %s -> %s ", point3, point2);
        return sVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x011a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static v63.s e(android.hardware.Camera.Parameters r16, android.graphics.Point r17, int r18, int r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v63.t.e(android.hardware.Camera$Parameters, android.graphics.Point, int, int, boolean):v63.s");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00e6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0065 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static v63.s f(android.hardware.Camera.Parameters r10, android.graphics.Point r11, int r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v63.t.f(android.hardware.Camera$Parameters, android.graphics.Point, int, boolean):v63.s");
    }

    public static s g(Camera.Parameters parameters, Point point, int i16, boolean z16) {
        ArrayList arrayList = new ArrayList(parameters.getSupportedPreviewSizes());
        Collections.sort(arrayList, new r(null));
        new ArrayList(parameters.getSupportedPictureSizes());
        m2.j("MicroMsg.MMSightCameraInfo", "tryFindPreviewSizeAnyWay supportedPreviewSizes: %s", s63.d.u(arrayList));
        int i17 = point.x;
        m2.j("MicroMsg.MMSightCameraInfo", "screen.x: %d, screen.y: %d, ratio: %f, upperBoundPrewView: %s", Integer.valueOf(i17), Integer.valueOf(point.y), Float.valueOf(i17 / point.y), Integer.valueOf(i16));
        x8.w(a3.f181960a);
        s sVar = new s();
        Point pointA = a(arrayList, point, z16, i16);
        sVar.f379426a = pointA;
        if (pointA == null) {
            Point point2 = new Point();
            Math.min(point.x, point.y);
            Math.max(point.x, point.y);
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Camera.Size size = (Camera.Size) it.next();
                int i18 = size.width;
                point2.x = i18;
                int i19 = size.height;
                point2.y = i19;
                if (i18 != i19 && Math.min(i18, i19) <= i16 && Math.max(point2.x, point2.y) <= 2000 && s63.d.d(point, point2, z16, false) != null) {
                    sVar.f379426a = null;
                    break;
                }
            }
        } else {
            sVar.f379427b = s63.d.d(point, pointA, z16, false);
            sVar.f379428c = s63.d.d(point, sVar.f379426a, z16, true);
        }
        m2.j("MicroMsg.MMSightCameraInfo", "final tryFindBestSize prewViewSize %s cropSize %s findcount %d with any way", sVar.f379426a, sVar.f379427b, 0);
        return sVar;
    }

    public static s h(Size[] sizeArr, Point point, int i16, boolean z16) {
        Arrays.sort(sizeArr, new q(null));
        m2.j("MicroMsg.MMSightCameraInfo", "tryFindPreviewSizeAnyWay supportedPreviewSizes: %s", s63.d.t(sizeArr));
        int i17 = point.x;
        m2.j("MicroMsg.MMSightCameraInfo", "screen.x: %d, screen.y: %d, ratio: %f, upperBoundPrewView: %s", Integer.valueOf(i17), Integer.valueOf(point.y), Float.valueOf(i17 / point.y), Integer.valueOf(i16));
        x8.w(a3.f181960a);
        s sVar = new s();
        Point pointB = b(sizeArr, point, z16, i16);
        sVar.f379426a = pointB;
        if (pointB == null) {
            Point point2 = new Point();
            Math.min(point.x, point.y);
            Math.max(point.x, point.y);
            int length = sizeArr.length;
            int i18 = 0;
            while (true) {
                if (i18 >= length) {
                    break;
                }
                Size size = sizeArr[i18];
                point2.x = size.getWidth();
                int height = size.getHeight();
                point2.y = height;
                int i19 = point2.x;
                if (i19 != height && Math.min(i19, height) <= i16 && Math.max(point2.x, point2.y) <= 2000 && s63.d.d(point, point2, z16, false) != null) {
                    sVar.f379426a = null;
                    break;
                }
                i18++;
            }
        } else {
            sVar.f379427b = s63.d.d(point, pointB, z16, false);
            sVar.f379428c = s63.d.d(point, sVar.f379426a, z16, true);
        }
        m2.j("MicroMsg.MMSightCameraInfo", "final tryFindBestSize prewViewSize %s cropSize %s findcount %d with any way", sVar.f379426a, sVar.f379427b, 0);
        return sVar;
    }

    public static s i(Size[] sizeArr, Point point, int i16, boolean z16) {
        Arrays.sort(sizeArr, new q(null));
        m2.j("MicroMsg.MMSightCameraInfo", "tryFindPreviewSizeAnyWayV1 isRoate:%b,supportedPreviewSizes: %s", Boolean.valueOf(z16), s63.d.t(sizeArr));
        int i17 = point.x;
        m2.j("MicroMsg.MMSightCameraInfo", "screen.x: %d, screen.y: %d, ratio: %f, upperBoundPrewView: %s", Integer.valueOf(i17), Integer.valueOf(point.y), Float.valueOf(i17 / point.y), Integer.valueOf(i16));
        x8.w(a3.f181960a);
        s sVar = new s();
        Point pointB = b(sizeArr, point, z16, i16);
        sVar.f379426a = pointB;
        if (pointB == null) {
            Point point2 = new Point();
            Math.min(point.x, point.y);
            Math.max(point.x, point.y);
            int length = sizeArr.length;
            int i18 = 0;
            while (true) {
                if (i18 >= length) {
                    break;
                }
                Size size = sizeArr[i18];
                point2.x = size.getWidth();
                int height = size.getHeight();
                point2.y = height;
                int i19 = point2.x;
                if (i19 != height && Math.min(i19, height) <= i16 && Math.max(point2.x, point2.y) <= 2000 && s63.d.d(point, point2, z16, false) != null) {
                    sVar.f379426a = point2;
                    break;
                }
                i18++;
            }
        } else {
            sVar.f379427b = s63.d.d(point, pointB, z16, false);
            sVar.f379428c = s63.d.d(point, sVar.f379426a, z16, true);
        }
        m2.j("MicroMsg.MMSightCameraInfo", "final tryFindPreviewSizeAnyWayV1 prewViewSize %s cropSize %s findcount %d with any way", sVar.f379426a, sVar.f379427b, 0);
        return sVar;
    }
}
