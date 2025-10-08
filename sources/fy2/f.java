package fy2;

import com.tencent.mapsdk.internal.km;
import com.tencent.mm.autogen.mmdata.rpt.UpgradeBootStageDetailReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.UpgradeBootStatusReportStruct;
import com.tencent.mm.plugin.appbrand.jsapi.ge;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import e81.j;
import e81.n;
import java.io.File;
import v55.c1;
import v55.y;
import wq4.jm3;

/* loaded from: classes9.dex */
public abstract class f {
    public static void a() {
        try {
            Iterable<x1> iterableT = w6.t(a3.f181960a.getExternalCacheDir().getAbsolutePath(), false);
            if (iterableT == null) {
                return;
            }
            for (x1 x1Var : iterableT) {
                String str = x1Var.f199918b;
                if (str.startsWith("mm_patch") && str.endsWith("tmp")) {
                    x1Var.a();
                }
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", th6, "", new Object[0]);
        }
    }

    public static boolean b(String str, int i16) {
        boolean zSafeDeleteFile = false;
        if (i16 == 0) {
            return false;
        }
        try {
            File file = new File(str);
            m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "newApk.size = " + file.length(), null);
            zSafeDeleteFile = SharePatchFileUtil.safeDeleteFile(file);
            m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "\u5408\u6210\u5931\u8d25\uff0c\u4e0d\u4fdd\u7559\u6587\u4ef6\uff0c\u9632\u6b62\u51fa\u73b0\u68c0\u6d4b\u6587\u4ef6\u5b58\u5728\u5c31\u53bb\u5b89\u88c5\uff0c\u56e0\u4e3a\u73b0\u5728\u6ca1\u6709md5\u4e86, deleteDownloadPatch = " + zSafeDeleteFile, null);
            return zSafeDeleteFile;
        } catch (Exception unused) {
            m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "deleteDownloadPatch = " + zSafeDeleteFile, null);
            return zSafeDeleteFile;
        }
    }

    public static boolean c() {
        return c1.f378898a.i(y.RepairerConfig_Updater_HdiffMOCKOLDAPK_Int, 0) == 1;
    }

    public static int d(String str, String str2, String str3, String str4, String str5) throws Throwable {
        int iB;
        File file = new File(str4);
        String str6 = null;
        if (str == null || str2 == null || str3 == null) {
            b(str3, -5);
            m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "deleteOldDeltaPatch = " + SharePatchFileUtil.safeDeleteFile(file), null);
            return -5;
        }
        try {
            try {
                w6.v(w6.s(str3));
                File file2 = new File(str);
                File file3 = new File(str3);
                File file4 = new File(str2);
                File file5 = new File(str4);
                try {
                    file3.deleteOnExit();
                    w6.e(str3);
                    try {
                        if (!file2.exists() || !file4.exists()) {
                            if (file4.exists()) {
                                g0.INSTANCE.idkeyStat(614L, 175L, 1L, false);
                            } else {
                                g0.INSTANCE.idkeyStat(614L, 174L, 1L, false);
                            }
                            m2.e("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk:.HdiffApk file not found in merge(): oldFile.exists()=%s , newFile.exists()=%s , patch.exists()=%s ", Boolean.valueOf(file2.exists()), Boolean.valueOf(file3.exists()), Boolean.valueOf(file4.exists()));
                            a();
                            b(str3, -1);
                            m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "deleteOldDeltaPatch = " + SharePatchFileUtil.safeDeleteFile(file5), null);
                            return -1;
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (file5.exists()) {
                            try {
                                iB = ly0.a.b(file2, file4, file3, file5);
                            } catch (Exception e16) {
                                e = e16;
                                file = file5;
                                str6 = "MicroMsg.Tinker.MergeHDiffApk.HdiffApk";
                                m2.n(str6, e, ".HdiffApk merge apk failed.", new Object[0]);
                                a();
                                b(str3, -1);
                                m2.j(str6, "deleteOldDeltaPatch = " + SharePatchFileUtil.safeDeleteFile(file), null);
                                return -4;
                            } catch (OutOfMemoryError e17) {
                                e = e17;
                                file = file5;
                                str6 = "MicroMsg.Tinker.MergeHDiffApk.HdiffApk";
                                g0.INSTANCE.idkeyStat(614L, 201L, 1L, false);
                                m2.n(str6, e, ".HdiffApk merge apk failed.", new Object[0]);
                                a();
                                b(str3, -1);
                                m2.j(str6, "deleteOldDeltaPatch = " + SharePatchFileUtil.safeDeleteFile(file), null);
                                return -6;
                            } catch (Throwable th6) {
                                th = th6;
                                file = file5;
                                str6 = "MicroMsg.Tinker.MergeHDiffApk.HdiffApk";
                                a();
                                b(str3, -1);
                                m2.j(str6, "deleteOldDeltaPatch = " + SharePatchFileUtil.safeDeleteFile(file), null);
                                throw th;
                            }
                        } else {
                            iB = ly0.a.b(file2, file4, file3, null);
                        }
                        try {
                            long jCurrentTimeMillis2 = (System.currentTimeMillis() - jCurrentTimeMillis) / 1000;
                            g(jCurrentTimeMillis2, file4.length());
                            f(iB);
                            m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.HdiffApk:statusCode = %d\uff0c stayTime= %d", Integer.valueOf(iB), Long.valueOf(jCurrentTimeMillis2));
                            if (iB == 303) {
                                m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "HdiffApk happen check crc error, deleteNewApkFile, delete? success = " + w6.h(str3), null);
                            }
                            if (iB != 0) {
                                m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk:merge failed in patchLessMemory()", null);
                                a();
                                b(str3, iB);
                                m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "deleteOldDeltaPatch = " + SharePatchFileUtil.safeDeleteFile(file5), null);
                                return iB;
                            }
                            m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "HdiffApk response.newApkMd5:%s file md5:%s", str5, w6.q(str3));
                            a();
                            b(str3, 0);
                            m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "deleteOldDeltaPatch = " + SharePatchFileUtil.safeDeleteFile(file5), null);
                            return 0;
                        } catch (Exception e18) {
                            e = e18;
                            str6 = "MicroMsg.Tinker.MergeHDiffApk.HdiffApk";
                            file = file5;
                            m2.n(str6, e, ".HdiffApk merge apk failed.", new Object[0]);
                            a();
                            b(str3, -1);
                            m2.j(str6, "deleteOldDeltaPatch = " + SharePatchFileUtil.safeDeleteFile(file), null);
                            return -4;
                        } catch (OutOfMemoryError e19) {
                            e = e19;
                            str6 = "MicroMsg.Tinker.MergeHDiffApk.HdiffApk";
                            file = file5;
                            g0.INSTANCE.idkeyStat(614L, 201L, 1L, false);
                            m2.n(str6, e, ".HdiffApk merge apk failed.", new Object[0]);
                            a();
                            b(str3, -1);
                            m2.j(str6, "deleteOldDeltaPatch = " + SharePatchFileUtil.safeDeleteFile(file), null);
                            return -6;
                        } catch (Throwable th7) {
                            th = th7;
                            str6 = "MicroMsg.Tinker.MergeHDiffApk.HdiffApk";
                            file = file5;
                            a();
                            b(str3, -1);
                            m2.j(str6, "deleteOldDeltaPatch = " + SharePatchFileUtil.safeDeleteFile(file), null);
                            throw th;
                        }
                    } catch (Exception e26) {
                        e = e26;
                    } catch (OutOfMemoryError e27) {
                        e = e27;
                    } catch (Throwable th8) {
                        th = th8;
                    }
                } catch (Exception e28) {
                    e = e28;
                    str6 = "MicroMsg.Tinker.MergeHDiffApk.HdiffApk";
                } catch (OutOfMemoryError e29) {
                    e = e29;
                    str6 = "MicroMsg.Tinker.MergeHDiffApk.HdiffApk";
                } catch (Throwable th9) {
                    th = th9;
                    str6 = "MicroMsg.Tinker.MergeHDiffApk.HdiffApk";
                }
            } catch (Exception e36) {
                e = e36;
            } catch (OutOfMemoryError e37) {
                e = e37;
            } catch (Throwable th10) {
                th = th10;
            }
        } catch (Throwable th11) {
            th = th11;
        }
    }

    public static void e() {
        try {
            String string = r4.H(a3.e()).getString("update_old_delata_file_head_infor_tmp", "");
            String string2 = r4.H(a3.e()).getString("update_old_delata_file_tmp", "");
            if (!x8.K0(string) && w6.h(string)) {
                m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "removeUnUseFile, headinfo_file = " + string, null);
                r4.H(a3.e()).putString("update_old_delata_file_head_infor_tmp", "");
            }
            if (x8.K0(string) || !w6.h(string2)) {
                return;
            }
            m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "removeUnUseFile, headinfo_file = " + string2, null);
            r4.H(a3.e()).putString("update_old_delata_file_tmp", "");
        } catch (Exception unused) {
        }
    }

    public static void f(int i16) {
        m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk.HdiffApk: reportErrorLog statusCode = %s.", Integer.valueOf(i16));
        if (i16 != 0) {
            g0.INSTANCE.idkeyStat(614L, 150L, 1L, false);
            m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk.HdiffApk: reportErrorLog status = common error", null);
        }
        if (i16 == 0) {
            m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk.HdiffApk: reportErrorLog status = PATCH_SUCCESS", null);
        }
        if (i16 == 101) {
            m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk.HdiffApk: reportErrorLog status = PATCH_VIRTUAL_IN_BEGIN_ERROR", null);
            g0.INSTANCE.idkeyStat(614L, 190L, 1L, false);
            return;
        }
        if (i16 == 102) {
            m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk.HdiffApk: reportErrorLog status = PATCH_VIRTUAL_IN_END_ERROR", null);
            g0.INSTANCE.idkeyStat(614L, 191L, 1L, false);
            return;
        }
        switch (i16) {
            case 301:
                m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk.HdiffApk: reportErrorLog status = PATCH_OPENREAD_ERROR", null);
                g0.INSTANCE.idkeyStat(614L, 151L, 1L, false);
                break;
            case 302:
                m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk.HdiffApk: reportErrorLog status = PATCH_OPENWRITE_ERROR", null);
                g0.INSTANCE.idkeyStat(614L, 152L, 1L, false);
                break;
            case 303:
                m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk.HdiffApk: reportErrorLog status = PATCH_OPENWRITE_ERROR", null);
                g0.INSTANCE.idkeyStat(614L, 153L, 1L, false);
                break;
            case 304:
                m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk.HdiffApk: reportErrorLog status = PATCH_CLOSEFILE_ERROR", null);
                g0.INSTANCE.idkeyStat(614L, 154L, 1L, false);
                break;
            case 305:
                m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk.HdiffApk: reportErrorLog status = PATCH_MEM_ERROR", null);
                g0.INSTANCE.idkeyStat(614L, 155L, 1L, false);
                break;
            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_RESET /* 306 */:
                m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk.HdiffApk: reportErrorLog status = PATCH_HDIFFINFO_ERROR", null);
                g0.INSTANCE.idkeyStat(614L, 156L, 1L, false);
                break;
            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_RELEASE /* 307 */:
                m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk.HdiffApk: reportErrorLog status = PATCH_COMPRESSTYPE_ERROR", null);
                g0.INSTANCE.idkeyStat(614L, 157L, 1L, false);
                break;
            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_ON_ERROR /* 308 */:
                m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk.HdiffApk: reportErrorLog status = PATCH_ZIPPATCH_ERROR", null);
                g0.INSTANCE.idkeyStat(614L, 158L, 1L, false);
                break;
            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_SET_URL /* 309 */:
                m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk.HdiffApk: reportErrorLog status = PATCH_ZIPDIFFINFO_ERROR", null);
                g0.INSTANCE.idkeyStat(614L, 159L, 1L, false);
                break;
            case 310:
                m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk.HdiffApk: reportErrorLog status = PATCH_OLDDECOMPRESS_ERROR", null);
                g0.INSTANCE.idkeyStat(614L, 160L, 1L, false);
                break;
            case 311:
                m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk.HdiffApk: reportErrorLog status = PATCH_OLDSTREAM_ERROR", null);
                g0.INSTANCE.idkeyStat(614L, 161L, 1L, false);
                break;
            case 312:
                m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk.HdiffApk: reportErrorLog status = PATCH_NEWSTREAM_ERROR", null);
                g0.INSTANCE.idkeyStat(614L, 162L, 1L, false);
                break;
            case 313:
                m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk.HdiffApk: reportErrorLog status = PATCH_FILE_OPENREAD_ERROR_INPUT_OPEN", null);
                g0.INSTANCE.idkeyStat(614L, 163L, 1L, false);
                break;
            case 314:
                m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk.HdiffApk: reportErrorLog status = PATCH_FILE_OPENREAD_ERROR_OPEN_STREAM", null);
                g0.INSTANCE.idkeyStat(614L, 164L, 1L, false);
                break;
            case n.CTRL_INDEX /* 315 */:
                m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk.HdiffApk: reportErrorLog status = PATCH_OPENREAD_ERROR_OLDZIPPATH", null);
                g0.INSTANCE.idkeyStat(614L, 165L, 1L, false);
                break;
            case e81.e.CTRL_INDEX /* 316 */:
                m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk.HdiffApk: reportErrorLog status = PATCH_OPENREAD_ERROR_OLDZIP_STREAM", null);
                g0.INSTANCE.idkeyStat(614L, 166L, 1L, false);
                break;
            case j.CTRL_INDEX /* 317 */:
                m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk.HdiffApk: reportErrorLog status = PATCH_OPENREAD_ERROR_NEW_ZIP_RESULT", null);
                g0.INSTANCE.idkeyStat(614L, 167L, 1L, false);
                break;
            case e81.f.CTRL_INDEX /* 318 */:
                m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk.HdiffApk: reportErrorLog status = PATCH_OLDDATA_ERROR_CESIZE", null);
                g0.INSTANCE.idkeyStat(614L, 168L, 1L, false);
                break;
            case 319:
                m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk.HdiffApk: reportErrorLog status = PATCH_OLDDATA_ERROR_OLDCRC", null);
                g0.INSTANCE.idkeyStat(614L, 169L, 1L, false);
                break;
            case km.f31538e /* 320 */:
                m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk.HdiffApk: reportErrorLog status = PATCH_OLDDATA_ERROR_STREAMSIZE", null);
                g0.INSTANCE.idkeyStat(614L, 170L, 1L, false);
                break;
            case 321:
                m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk.HdiffApk: reportErrorLog status = PATCH_HPATCH_ERROR", null);
                g0.INSTANCE.idkeyStat(614L, 171L, 1L, false);
                break;
            case 322:
                m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk.HdiffApk: reportErrorLog status = PATCH_CHECKCRC_ERROR", null);
                g0.INSTANCE.idkeyStat(614L, 172L, 1L, false);
                break;
            case ge.CTRL_INDEX /* 323 */:
                m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk.HdiffApk: reportErrorLog status = PATCH_CHECKCRC_STREAM_ERROR", null);
                g0.INSTANCE.idkeyStat(614L, 173L, 1L, false);
                break;
            default:
                m2.j("MicroMsg.Tinker.MergeHDiffApk.HdiffApk", "MicroMsg.MergePatchApk.HdiffApk: reportErrorLog status = others", null);
                g0.INSTANCE.idkeyStat(614L, 192L, 1L, false);
                break;
        }
    }

    public static void g(long j16, long j17) {
        if (j16 <= 5) {
            g0.INSTANCE.idkeyStat(614L, 131L, 1L, false);
            return;
        }
        if (j16 <= 10) {
            g0.INSTANCE.idkeyStat(614L, 132L, 1L, false);
            return;
        }
        if (j16 <= 20) {
            g0.INSTANCE.idkeyStat(614L, 133L, 1L, false);
        } else if (j16 <= 40) {
            g0.INSTANCE.idkeyStat(614L, 134L, 1L, false);
        } else {
            g0.INSTANCE.idkeyStat(614L, 135L, 1L, false);
        }
    }

    public static void h(int i16, int i17) {
        j(i16, i17, 0, 0, 0, 0);
    }

    public static void i(int i16, int i17, int i18) {
        j(i16, i17, i18, 0, 0, 0);
    }

    public static void j(int i16, int i17, int i18, int i19, int i26, int i27) {
        try {
            UpgradeBootStageDetailReportStruct upgradeBootStageDetailReportStruct = new UpgradeBootStageDetailReportStruct();
            upgradeBootStageDetailReportStruct.f58562d = i16;
            upgradeBootStageDetailReportStruct.f58564f = i17;
            long j16 = i27;
            upgradeBootStageDetailReportStruct.f58565g = j16;
            upgradeBootStageDetailReportStruct.f58566h = i19;
            upgradeBootStageDetailReportStruct.f58570l = i26;
            upgradeBootStageDetailReportStruct.f58563e = ly2.e.f301316f;
            if (i16 == 3) {
                upgradeBootStageDetailReportStruct.f58567i = j16;
                upgradeBootStageDetailReportStruct.f58568j = i27 + i19;
            }
            upgradeBootStageDetailReportStruct.f58569k = i18;
            upgradeBootStageDetailReportStruct.k();
            m2.j("MicroMsg.Tinker.MergeHrepotDiffApk", "report logbuffer(25395) : " + upgradeBootStageDetailReportStruct.n(), null);
        } catch (Exception e16) {
            m2.e("MicroMsg.Tinker.MergeHrepotDiffApk", "report logbuffer(25395), error = " + e16, null);
        }
    }

    public static void k(int i16) {
        l(i16, -100, 0L, -1L, 1L);
    }

    public static void l(int i16, int i17, long j16, long j17, long j18) {
        try {
            jm3 jm3VarK = ly2.e.k();
            long j19 = jm3VarK != null ? (jm3VarK.f402537i - jm3VarK.f402536h) / 1000 : 0L;
            UpgradeBootStatusReportStruct upgradeBootStatusReportStruct = new UpgradeBootStatusReportStruct();
            upgradeBootStatusReportStruct.f58572e = i16;
            upgradeBootStatusReportStruct.f58571d = j18;
            upgradeBootStatusReportStruct.f58573f = i17;
            upgradeBootStatusReportStruct.f58574g = j16;
            upgradeBootStatusReportStruct.f58576i = j19;
            upgradeBootStatusReportStruct.f58577j = j19 + j16;
            upgradeBootStatusReportStruct.f58575h = j17;
            if (j16 > 0 && jm3VarK != null) {
                upgradeBootStatusReportStruct.f58578k = (System.currentTimeMillis() - jm3VarK.f402536h) / 1000;
            }
            upgradeBootStatusReportStruct.k();
            m2.j("MicroMsg.Tinker.MergeHrepotDiffApk", "report logbuffer(23550) : " + upgradeBootStatusReportStruct.n(), null);
        } catch (Exception e16) {
            m2.e("MicroMsg.Tinker.MergeHrepotDiffApk", "report logbuffer(23550), error = " + e16, null);
        }
    }
}
