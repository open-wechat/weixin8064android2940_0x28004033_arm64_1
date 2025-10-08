package vn;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class w {

    /* renamed from: a, reason: collision with root package name */
    public RandomAccessFile f384946a;

    /* renamed from: b, reason: collision with root package name */
    public RandomAccessFile f384947b;

    /* renamed from: c, reason: collision with root package name */
    public v f384948c;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f384949d;

    /* renamed from: e, reason: collision with root package name */
    public final long f384950e;

    public w(long j16) {
        this.f384950e = 0L;
        this.f384950e = j16;
    }

    public final void a() {
        this.f384946a = new RandomAccessFile("/proc/stat", "r");
        long j16 = this.f384950e;
        if (j16 > 0) {
            this.f384947b = new RandomAccessFile("/proc/" + j16 + "/stat", "r");
        }
    }

    public final void b(int i16, String str, String str2) throws NumberFormatException {
        String[] strArrSplit;
        String str3;
        if (str == null || str.length() <= 0) {
            m2.e(" MicroMsg.CpuUsage", "unable to get cpu line cpuId[%d]", Integer.valueOf(i16));
            return;
        }
        String[] strArrSplit2 = str.split("[ ]+");
        if (strArrSplit2[0].indexOf("cpu") != -1) {
            if (i16 != -1) {
                if (this.f384949d == null) {
                    this.f384949d = new ArrayList();
                }
                if (i16 < this.f384949d.size()) {
                    ((v) this.f384949d.get(i16)).a(strArrSplit2);
                    return;
                }
                v vVar = new v(this);
                vVar.a(strArrSplit2);
                this.f384949d.add(vVar);
                return;
            }
            if (this.f384948c == null) {
                this.f384948c = new v(this, this.f384950e);
            }
            v vVar2 = this.f384948c;
            long j16 = vVar2.f384927d;
            if (j16 <= 0) {
                vVar2.a(strArrSplit2);
                return;
            }
            if (str2 == null || str2.length() <= 0 || (strArrSplit = str2.split("[ ]+")) == null || strArrSplit.length <= 0 || (str3 = strArrSplit[0]) == null || Long.parseLong(str3, 10) != j16) {
                m2.e(" MicroMsg.CpuUsage", "update but pid not match[%d, %s] update nothing", Long.valueOf(j16), str2);
                return;
            }
            long j17 = Long.parseLong(strArrSplit[13], 10);
            long j18 = Long.parseLong(strArrSplit[14], 10);
            long j19 = Long.parseLong(strArrSplit[15], 10);
            long j26 = Long.parseLong(strArrSplit[16], 10);
            long j27 = j17 + j18 + j19 + j26;
            long j28 = Long.parseLong(strArrSplit2[4], 10);
            boolean z16 = true;
            long j29 = 0;
            for (String str4 : strArrSplit2) {
                if (z16) {
                    z16 = false;
                } else {
                    j29 += Long.parseLong(str4, 10);
                }
            }
            long j36 = j28 - vVar2.f384926c;
            long j37 = j29 - vVar2.f384925b;
            long j38 = j27 - vVar2.f384928e;
            float f16 = j37;
            vVar2.f384924a = (int) (((j37 - j36) / f16) * 100.0f);
            vVar2.f384929f = (int) ((j38 / f16) * 100.0f);
            vVar2.f384925b = j29;
            vVar2.f384926c = j28;
            vVar2.f384928e = j27;
            m2.j(" MicroMsg.CpuUsage", "CpuUsageInfo(%d) CPU total=%d idle=%d usage=%d pid=%d pidTotal=%d mPidUsage=%d [%d, %d, %d, %d], [%d, %d, %d]", Integer.valueOf(vVar2.hashCode()), Long.valueOf(j29), Long.valueOf(j28), Integer.valueOf(vVar2.f384924a), Long.valueOf(j16), Long.valueOf(j27), Integer.valueOf(vVar2.f384929f), Long.valueOf(j17), Long.valueOf(j18), Long.valueOf(j19), Long.valueOf(j26), Long.valueOf(j37), Long.valueOf(j36), Long.valueOf(j38));
        }
    }

    public final void c() throws IOException, NumberFormatException {
        String line;
        String line2;
        RandomAccessFile randomAccessFile = this.f384947b;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.seek(0L);
                line = this.f384947b.readLine();
            } catch (IOException e16) {
                m2.e(" MicroMsg.CpuUsage", "Ops pidStatFile: " + e16, null);
            }
        } else {
            line = null;
        }
        RandomAccessFile randomAccessFile2 = this.f384946a;
        if (randomAccessFile2 != null) {
            try {
                randomAccessFile2.seek(0L);
                int i16 = -1;
                do {
                    line2 = this.f384946a.readLine();
                    b(i16, line2, line);
                    i16++;
                } while (line2 != null);
            } catch (IOException e17) {
                m2.e(" MicroMsg.CpuUsage", "Ops statFile: " + e17, null);
            }
        }
    }

    public void d() throws IOException {
        try {
            a();
            c();
            RandomAccessFile randomAccessFile = this.f384946a;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            RandomAccessFile randomAccessFile2 = this.f384947b;
            if (randomAccessFile2 != null) {
                randomAccessFile2.close();
            }
        } catch (Exception e16) {
            m2.n(" MicroMsg.CpuUsage", e16, "update e:", new Object[0]);
            RandomAccessFile randomAccessFile3 = this.f384946a;
            if (randomAccessFile3 != null) {
                try {
                    randomAccessFile3.close();
                } catch (Exception unused) {
                }
                this.f384946a = null;
            }
            RandomAccessFile randomAccessFile4 = this.f384947b;
            if (randomAccessFile4 != null) {
                try {
                    randomAccessFile4.close();
                } catch (Exception unused2) {
                }
                this.f384947b = null;
            }
        }
    }

    public String toString() throws IOException {
        d();
        StringBuffer stringBuffer = new StringBuffer();
        if (this.f384948c != null) {
            stringBuffer.append("Cpu Total : ");
            stringBuffer.append(this.f384948c.f384924a);
            stringBuffer.append("%");
            long j16 = this.f384950e;
            if (j16 > 0) {
                stringBuffer.append("pid(");
                stringBuffer.append(j16 + ") :");
                stringBuffer.append(this.f384948c.f384929f);
                stringBuffer.append("%");
            }
        }
        if (this.f384949d != null) {
            for (int i16 = 0; i16 < this.f384949d.size(); i16++) {
                v vVar = (v) this.f384949d.get(i16);
                stringBuffer.append(" Cpu Core(" + i16 + ") : ");
                stringBuffer.append(vVar.f384924a);
                stringBuffer.append("%");
            }
        }
        return stringBuffer.toString();
    }
}
