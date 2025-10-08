package f73;

import android.os.StatFs;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q7;
import com.tencent.mm.storage.z2;
import com.tencent.mm.vfs.r6;
import com.tencent.thumbplayer.api.TPPlayerMsg;

/* loaded from: classes8.dex */
public class s1 implements Runnable {
    public s1(g2 g2Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        long j16;
        int iRound;
        int i16;
        boolean z16;
        long j17;
        long j18;
        long j19;
        long j26;
        long j27;
        int iRound2;
        long j28;
        long blockSize;
        try {
            r6 r6Var = new r6(z2.f184811a + "SdcardInfo.cfg");
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(340L, r6Var.m() ? 10L : 11L, 1L, true);
            boolean zC = q7.c();
            String path = eo.m.a().getPath();
            String path2 = eo.m.b().getPath();
            StatFs statFs = new StatFs(path);
            long blockSize2 = statFs.getBlockSize();
            long blockCount = statFs.getBlockCount();
            long availableBlocks = statFs.getAvailableBlocks();
            long j29 = blockSize2 * blockCount;
            long j36 = blockSize2 * availableBlocks;
            int iRound3 = blockCount > 0 ? Math.round((availableBlocks * 100.0f) / blockCount) : -1;
            StatFs statFs2 = new StatFs(path2);
            long blockSize3 = statFs2.getBlockSize();
            long blockCount2 = statFs2.getBlockCount();
            long availableBlocks2 = statFs2.getAvailableBlocks();
            long j37 = blockSize3 * blockCount2;
            long j38 = blockSize3 * availableBlocks2;
            if (blockCount2 > 0) {
                j16 = availableBlocks2;
                try {
                    iRound = Math.round((availableBlocks2 * 100.0f) / blockCount2);
                } catch (Exception e16) {
                    e = e16;
                    str = "MicroMsg.SubCoreBaseMonitor";
                    m2.n(str, e, "reportSDStatus err!", new Object[0]);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(340L, 8L, 1L, true);
                }
            } else {
                j16 = availableBlocks2;
                iRound = -1;
            }
            boolean zEquals = vj0.b.Z().equals(path2);
            if (zEquals) {
                i16 = iRound;
                z16 = zEquals;
                j17 = blockCount2;
                j18 = blockSize3;
                j19 = j37;
                j26 = j38;
                j27 = j16;
                iRound2 = i16;
                j28 = j17;
                blockSize = j18;
            } else {
                z16 = zEquals;
                StatFs statFs3 = new StatFs(vj0.b.Z());
                i16 = iRound;
                blockSize = statFs3.getBlockSize();
                j17 = blockCount2;
                long blockCount3 = statFs3.getBlockCount();
                j18 = blockSize3;
                long availableBlocks3 = statFs3.getAvailableBlocks();
                long j39 = blockSize * blockCount3;
                long j46 = blockSize * availableBlocks3;
                if (blockCount3 > 0) {
                    j26 = j46;
                    j19 = j39;
                    j27 = availableBlocks3;
                    iRound2 = Math.round((availableBlocks3 * 100.0f) / blockCount3);
                    blockSize = blockSize;
                    j28 = blockCount3;
                } else {
                    j26 = j46;
                    j28 = blockCount3;
                    iRound2 = i16;
                    j19 = j39;
                    j27 = availableBlocks3;
                }
            }
            String strA = q7.a(vj0.b.Z());
            String strA2 = q7.a(path);
            Object[] objArr = new Object[26];
            objArr[0] = path;
            objArr[1] = path2;
            objArr[2] = vj0.b.Z();
            objArr[3] = strA;
            objArr[4] = Boolean.valueOf(zC);
            objArr[5] = Long.valueOf(blockSize2);
            objArr[6] = Long.valueOf(blockCount);
            objArr[7] = Long.valueOf(availableBlocks);
            objArr[8] = Long.valueOf(j29);
            objArr[9] = Long.valueOf(j36);
            objArr[10] = Integer.valueOf(iRound3);
            objArr[11] = Long.valueOf(j18);
            objArr[12] = Long.valueOf(j17);
            objArr[13] = Long.valueOf(j16);
            objArr[14] = Long.valueOf(j37);
            objArr[15] = Long.valueOf(j38);
            objArr[16] = Integer.valueOf(i16);
            objArr[17] = Boolean.valueOf(z16);
            objArr[18] = Long.valueOf(blockSize);
            objArr[19] = Long.valueOf(j28);
            objArr[20] = Long.valueOf(j27);
            objArr[21] = Long.valueOf(j19);
            objArr[22] = Long.valueOf(j26);
            objArr[23] = Integer.valueOf(iRound2);
            objArr[24] = Integer.valueOf(r6Var.m() ? 1 : 0);
            objArr[25] = strA2;
            try {
                m2.j("MicroMsg.SubCoreBaseMonitor", "summerStorage [%s, %s, %s] [%s] [%b] [%d,%d,%d,%d,%d,%d] [%d,%d,%d,%d,%d,%d] [%b] [%d,%d,%d,%d,%d,%d], [%d][%s]", objArr);
                str = "MicroMsg.SubCoreBaseMonitor";
                try {
                    g0Var.idkeyStat(340L, 0L, 1L, true);
                    g0Var.idkeyStat(340L, zC ? 1L : 2L, 1L, true);
                    g0Var.idkeyStat(340L, z16 ? 3L : 4L, 1L, true);
                    Object[] objArr2 = new Object[2];
                    objArr2[0] = 5000;
                    Object[] objArr3 = new Object[26];
                    objArr3[0] = path;
                    objArr3[1] = path2;
                    objArr3[2] = vj0.b.Z();
                    objArr3[3] = strA;
                    objArr3[4] = Integer.valueOf(zC ? 1 : 0);
                    objArr3[5] = Long.valueOf(blockSize2);
                    objArr3[6] = Long.valueOf(blockCount);
                    objArr3[7] = Long.valueOf(availableBlocks);
                    objArr3[8] = Long.valueOf(j29);
                    objArr3[9] = Long.valueOf(j36);
                    objArr3[10] = Integer.valueOf(iRound3);
                    objArr3[11] = Long.valueOf(j18);
                    objArr3[12] = Long.valueOf(j17);
                    objArr3[13] = Long.valueOf(j16);
                    objArr3[14] = Long.valueOf(j37);
                    objArr3[15] = Long.valueOf(j38);
                    objArr3[16] = Integer.valueOf(i16);
                    objArr3[17] = Integer.valueOf(z16 ? 1 : 0);
                    objArr3[18] = Long.valueOf(blockSize);
                    objArr3[19] = Long.valueOf(j28);
                    objArr3[20] = Long.valueOf(j27);
                    objArr3[21] = Long.valueOf(j19);
                    objArr3[22] = Long.valueOf(j26);
                    objArr3[23] = Integer.valueOf(iRound2);
                    objArr3[24] = Integer.valueOf(r6Var.m() ? 1 : 0);
                    objArr3[25] = strA2;
                    objArr2[1] = String.format("%s;%s;%s;%s;%d;%d;%d;%d;%d;%d;%d;%d;%d;%d;%d;%d;%d;%d;%d;%d;%d;%d;%d;%d;%d;%s", objArr3);
                    g0Var.c(11098, objArr2);
                    g0Var.c(11098, Integer.valueOf(TPPlayerMsg.TP_PLAYER_INFO_LONG0_PREPARE_TIMEOUT), path + ";" + strA2);
                    g0Var.c(11098, 5002, vj0.b.Z() + ";" + strA);
                    Object[] objArr4 = new Object[2];
                    objArr4[0] = 5003;
                    objArr4[1] = Integer.valueOf(r6Var.m() ? 1 : 0);
                    g0Var.c(11098, objArr4);
                    Object[] objArr5 = new Object[2];
                    objArr5[0] = 5004;
                    objArr5[1] = Integer.valueOf(zC ? 1 : 0);
                    g0Var.c(11098, objArr5);
                    g0Var.idkeyStat(340L, 7L, 1L, true);
                } catch (Exception e17) {
                    e = e17;
                    m2.n(str, e, "reportSDStatus err!", new Object[0]);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(340L, 8L, 1L, true);
                }
            } catch (Exception e18) {
                e = e18;
                str = "MicroMsg.SubCoreBaseMonitor";
            }
        } catch (Exception e19) {
            e = e19;
            str = "MicroMsg.SubCoreBaseMonitor";
        }
    }
}
