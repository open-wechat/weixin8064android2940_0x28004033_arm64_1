package com.tencent.mm.plugin.fav.ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.fragment.app.Fragment;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.sdk.platformtools.MMNativeJpeg;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import wq4.zk0;

/* loaded from: classes7.dex */
public abstract class o1 {

    /* renamed from: a */
    public static rj.j f95621a = new mn0.h(20, o1.class);

    /* renamed from: b */
    public static final Map f95622b;

    static {
        f95622b = new HashMap();
        HashMap map = new HashMap();
        f95622b = map;
        Integer numValueOf = Integer.valueOf(R.raw.app_attach_file_icon_video);
        map.put("avi", numValueOf);
        map.put("m4v", numValueOf);
        map.put("vob", numValueOf);
        map.put("mpeg", numValueOf);
        map.put("mpe", numValueOf);
        map.put("asx", numValueOf);
        map.put("asf", numValueOf);
        map.put("f4v", numValueOf);
        map.put("flv", numValueOf);
        map.put("mkv", numValueOf);
        map.put("wmv", numValueOf);
        map.put("wm", numValueOf);
        map.put("3gp", numValueOf);
        map.put("mp4", numValueOf);
        map.put("rmvb", numValueOf);
        map.put("rm", numValueOf);
        map.put("ra", numValueOf);
        map.put("ram", numValueOf);
        Integer numValueOf2 = Integer.valueOf(R.raw.app_attach_file_icon_music);
        map.put("mp3pro", numValueOf2);
        map.put("vqf", numValueOf2);
        map.put("cd", numValueOf2);
        map.put("md", numValueOf2);
        map.put("mod", numValueOf2);
        map.put("vorbis", numValueOf2);
        map.put("au", numValueOf2);
        map.put("amr", numValueOf2);
        map.put("silk", numValueOf2);
        map.put("wma", numValueOf2);
        map.put("mmf", numValueOf2);
        map.put("mid", numValueOf2);
        map.put("midi", numValueOf2);
        map.put("mp3", numValueOf2);
        map.put("aac", numValueOf2);
        map.put("ape", numValueOf2);
        map.put("aiff", numValueOf2);
        map.put("aif", numValueOf2);
        Integer numValueOf3 = Integer.valueOf(R.raw.app_attach_file_icon_pic);
        map.put("jfif", numValueOf3);
        map.put("tiff", numValueOf3);
        map.put("tif", numValueOf3);
        map.put("jpe", numValueOf3);
        map.put("dib", numValueOf3);
        map.put("jpeg", numValueOf3);
        map.put("jpg", numValueOf3);
        map.put("png", numValueOf3);
        map.put("bmp", numValueOf3);
        map.put("gif", numValueOf3);
        Integer numValueOf4 = Integer.valueOf(R.raw.app_attach_file_icon_rar);
        map.put("rar", numValueOf4);
        map.put("zip", numValueOf4);
        map.put("7z", numValueOf4);
        map.put("iso", numValueOf4);
        map.put("cab", numValueOf4);
        Integer numValueOf5 = Integer.valueOf(R.raw.app_attach_file_icon_word);
        map.put("doc", numValueOf5);
        map.put("docx", numValueOf5);
        Integer numValueOf6 = Integer.valueOf(R.raw.app_attach_file_icon_ppt);
        map.put("ppt", numValueOf6);
        map.put("pptx", numValueOf6);
        Integer numValueOf7 = Integer.valueOf(R.raw.app_attach_file_icon_excel);
        map.put("xls", numValueOf7);
        map.put("xlsx", numValueOf7);
        Integer numValueOf8 = Integer.valueOf(R.raw.app_attach_file_icon_txt);
        map.put("txt", numValueOf8);
        map.put("rtf", numValueOf8);
        map.put("pdf", Integer.valueOf(R.raw.app_attach_file_icon_pdf));
        map.put("ofd", Integer.valueOf(R.raw.app_attach_file_icon_ofd));
        map.put(Platform.UNKNOWN, Integer.valueOf(R.raw.app_attach_file_icon_unknow));
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int a(com.tencent.mm.storage.i8 r15, com.tencent.mm.autogen.events.DoFavoriteEvent r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fav.ui.o1.a(com.tencent.mm.storage.i8, com.tencent.mm.autogen.events.DoFavoriteEvent, boolean):int");
    }

    public static Bitmap b(String str) {
        if (eo.h.c(8)) {
            return com.tencent.mm.sdk.platformtools.x.z(str, 1, -1);
        }
        return null;
    }

    public static Bitmap c(String str, int i16, int i17, boolean z16) {
        Bitmap bitmapG;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return null;
        }
        Bitmap bitmap = (Bitmap) ((mn0.h) f95621a).get(str);
        if (bitmap != null) {
            return bitmap;
        }
        if (z16 || !com.tencent.mm.vfs.w6.k(str)) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        Bitmap bitmapD = com.tencent.mm.graphics.e.d(str, options);
        if (bitmapD != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavExportLogic", "bitmap recycle %s", bitmapD);
            bitmapD.recycle();
        }
        boolean z17 = com.tencent.mm.sdk.platformtools.t2.c(options.outWidth, options.outHeight) && options.outWidth > 480;
        boolean z18 = com.tencent.mm.sdk.platformtools.t2.e(options.outWidth, options.outHeight) && options.outHeight > 480;
        if (z17 || z18) {
            int i18 = options.outHeight;
            int i19 = options.outWidth;
            while (i19 * i18 > 2764800) {
                i19 >>= 1;
                i18 >>= 1;
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavExportLogic", "fit long picture, beg %d*%d, after %d*%d", Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight), Integer.valueOf(Math.max(1, i19)), Integer.valueOf(Math.max(1, i18)));
        }
        int iA = com.tencent.mm.sdk.platformtools.l.a(str);
        if (iA != 90) {
        }
        if (MMNativeJpeg.IsJpegFile(str) && MMNativeJpeg.isProgressive(str)) {
            bitmapG = MMNativeJpeg.decodeAsBitmap(str);
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(bitmapG == null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavExportLogic", "Progressive jpeg, result isNull:%b", objArr);
        } else {
            bitmapG = com.tencent.mm.sdk.platformtools.x.G(str);
        }
        if (bitmapG == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavExportLogic", "getSuitableBmp fail, temBmp is null, filePath = " + str, null);
            return null;
        }
        Bitmap bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(bitmapG, iA);
        if (bitmapS0.getByteCount() > 20971520) {
            return bitmapS0;
        }
        ((mn0.h) f95621a).put(str, bitmapS0);
        return bitmapS0;
    }

    public static int d(String str) {
        if (((pa0.f2) ((vj.j8) bv4.n0.c(vj.j8.class))).da(str)) {
            return ((pa0.f2) ((vj.j8) bv4.n0.c(vj.j8.class))).ga();
        }
        Map map = f95622b;
        Integer num = (Integer) ((HashMap) map).get(str);
        return num == null ? ((Integer) ((HashMap) map).get(Platform.UNKNOWN)).intValue() : num.intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void e(int r18, int r19, int r20, android.app.Activity r21, androidx.fragment.app.Fragment r22, android.view.View r23, com.tencent.mm.ui.widget.snackbar.h r24, android.content.DialogInterface.OnClickListener r25, com.tencent.mm.ui.widget.snackbar.g r26, boolean r27, int r28) {
        /*
            Method dump skipped, instructions count: 686
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fav.ui.o1.e(int, int, int, android.app.Activity, androidx.fragment.app.Fragment, android.view.View, com.tencent.mm.ui.widget.snackbar.h, android.content.DialogInterface$OnClickListener, com.tencent.mm.ui.widget.snackbar.g, boolean, int):void");
    }

    public static void f(int i16, int i17, int i18, Activity activity, Fragment fragment, com.tencent.mm.ui.widget.snackbar.h hVar, DialogInterface.OnClickListener onClickListener, com.tencent.mm.ui.widget.snackbar.g gVar) {
        e(i16, i17, i18, activity, fragment, null, hVar, onClickListener, gVar, true, 0);
    }

    public static void g(int i16, int i17, Activity activity, com.tencent.mm.ui.widget.snackbar.g gVar) {
        f(-1, i16, i17, activity, null, null, null, gVar);
    }

    public static boolean h(com.tencent.mm.storage.i8 i8Var, DoFavoriteEvent doFavoriteEvent, String str, boolean z16, boolean z17, int i16) {
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(str));
            if (r6Var.m()) {
                if (r6Var.z() > ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).hb(i16)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavExportLogic", "checkMsgLegalInfo  file is big", null);
                    return true;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavExportLogic", "checkMsgLegalInfo  file not big", null);
            } else if (!z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavExportLogic", "checkMsgLegalInfo  not download finish \uff01attachFile.exists()", null);
                ((zk0) doFavoriteEvent.f51437g.f212557a.f410838f.getLast()).V = null;
            }
        }
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU != null) {
            if (qVarU.f347447l > ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).hb(i16)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavExportLogic", "checkMsgLegalInfo  file is big", null);
                return true;
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && com.tencent.mm.vfs.w6.k(str) && !z16) {
                if (qVarU.f347447l > com.tencent.mm.vfs.w6.l(str)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavExportLogic", "checkMsgLegalInfo  not download finish content.attachlen > datasize", null);
                    ((zk0) doFavoriteEvent.f51437g.f212557a.f410838f.getLast()).V = null;
                }
            }
        }
        if (qVarU != null) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavExportLogic", "checkMsgLegalInfo (content == null)", null);
        return false;
    }

    public static void i(DoFavoriteEvent doFavoriteEvent, int i16) {
        LinkedList linkedList = doFavoriteEvent.f51437g.f212557a.f410838f;
        dl.d4 d4Var = doFavoriteEvent.f51437g;
        if (linkedList == null || linkedList.size() == 0) {
            d4Var.f212568l = i16;
            return;
        }
        int i17 = d4Var.f212568l;
        if (i17 == -9) {
            return;
        }
        char c16 = (i16 > 0 || i17 > 0) ? (char) 1 : (char) 0;
        int i18 = 0;
        int i19 = 0;
        int i26 = 0;
        for (int i27 = 0; i27 < d4Var.f212557a.f410838f.size(); i27++) {
            int i28 = ((zk0) d4Var.f212557a.f410838f.get(i27)).O1;
            if (i28 == 0) {
                i19++;
            } else if (i28 == 1) {
                i26++;
            } else if (i28 == 2) {
                i18++;
            }
        }
        if (c16 > 0) {
            if (i18 > 0 || i26 > 0) {
                d4Var.f212568l = -9;
                return;
            } else {
                d4Var.f212568l = i16;
                return;
            }
        }
        if (i18 <= 0) {
            if (i26 > 0) {
                if (i19 == 0) {
                    d4Var.f212568l = -4;
                    return;
                } else {
                    if (i19 > 0) {
                        d4Var.f212568l = -6;
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (i26 > 0) {
            d4Var.f212568l = -8;
        } else if (i19 == 0) {
            d4Var.f212568l = -5;
        } else if (i19 > 0) {
            d4Var.f212568l = -7;
        }
    }

    public static int j(DoFavoriteEvent doFavoriteEvent, int i16) {
        LinkedList linkedList = doFavoriteEvent.f51437g.f212557a.f410838f;
        if (linkedList != null && linkedList.size() > 0) {
            zk0 zk0Var = (zk0) doFavoriteEvent.f51437g.f212557a.f410838f.getLast();
            if (i16 <= 0) {
                if (i16 == -5) {
                    zk0Var.m0(2);
                    zk0Var.V = null;
                } else if (i16 != -4) {
                    zk0Var.m0(0);
                } else {
                    zk0Var.m0(1);
                    zk0Var.V = null;
                }
            }
        }
        i(doFavoriteEvent, i16);
        return i16;
    }

    public static int k(DoFavoriteEvent doFavoriteEvent, zk0 zk0Var, int i16) {
        if (zk0Var == null) {
            j(doFavoriteEvent, i16);
            return i16;
        }
        if (i16 <= 0) {
            if (i16 == -5) {
                zk0Var.m0(2);
                zk0Var.V = null;
            } else if (i16 != -4) {
                zk0Var.m0(0);
            } else {
                zk0Var.m0(1);
                zk0Var.V = null;
            }
        }
        i(doFavoriteEvent, i16);
        return i16;
    }
}
