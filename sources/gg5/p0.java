package gg5;

/* loaded from: classes6.dex */
public class p0 {

    /* renamed from: a, reason: collision with root package name */
    public double f247051a;

    /* renamed from: b, reason: collision with root package name */
    public double f247052b;

    /* renamed from: c, reason: collision with root package name */
    public double f247053c = 1.0d;

    /* renamed from: d, reason: collision with root package name */
    public double[] f247054d = new double[0];

    public static p0 b(String str) {
        p0 p0Var = new p0();
        String[] strArrSplit = str.replace("(", "-").replace(")", "").split("-");
        if (strArrSplit == null || strArrSplit.length < 2) {
            w3.c("TimeRange", "getTimeRange, length error");
            return null;
        }
        int i16 = 0;
        double dB = b0.b(strArrSplit[0]);
        if (dB < 0.0d || dB > 24.0d) {
            w3.c("TimeRange", "getTimeRange, bind.rangeFrom.timeStart parse error");
            return null;
        }
        p0Var.f247051a = dB;
        double dB2 = b0.b(strArrSplit[1]);
        if (dB2 < 0.0d || dB2 > 24.0d) {
            w3.c("TimeRange", "getTimeRange, bind.rangeFrom.timeEnd parse error");
            return null;
        }
        p0Var.f247052b = dB2;
        if (strArrSplit.length == 3) {
            a0 a0VarD = b0.d(strArrSplit[2]);
            if (!a0VarD.f246893a) {
                w3.c("TimeRange", "getTimeRange, scale parse error");
                return null;
            }
            double dA = a0VarD.a();
            if (dA < 0.0d || dA > 1000000.0001d) {
                w3.c("TimeRange", "getTimeRange, scale parse value error");
                return null;
            }
            p0Var.f247053c = dA;
        } else if (strArrSplit.length > 3) {
            double[] dArr = new double[strArrSplit.length - 2];
            while (true) {
                int i17 = i16 + 2;
                if (i17 >= strArrSplit.length) {
                    p0Var.f247054d = dArr;
                    break;
                }
                a0 a0VarD2 = b0.d(strArrSplit[i17]);
                if (!a0VarD2.f246893a) {
                    w3.c("TimeRange", "getTimeRange, scales parse error");
                    return null;
                }
                double dA2 = a0VarD2.a();
                if (dA2 < 0.0d || dA2 > 1000000.0001d) {
                    break;
                }
                dArr[i16] = dA2;
                i16++;
            }
            w3.c("TimeRange", "getTimeRange, scales parse value error");
            return null;
        }
        return p0Var;
    }

    public double a(double d16) {
        double d17 = this.f247051a;
        if (d16 < d17) {
            return 0.0d;
        }
        double d18 = this.f247052b;
        if (d16 > d18) {
            return 0.0d;
        }
        double[] dArr = this.f247054d;
        if (dArr == null || dArr.length == 0) {
            return this.f247053c;
        }
        int i16 = 0;
        if (dArr.length == 1) {
            return dArr[0];
        }
        if (d16 == d18) {
            return dArr[dArr.length - 1];
        }
        int length = dArr.length - 1;
        double d19 = (d18 - d17) / length;
        double d26 = d16 - d17;
        while (i16 < length) {
            int i17 = i16 + 1;
            double d27 = i16 * d19;
            if (d26 <= i17 * d19) {
                double[] dArr2 = this.f247054d;
                double d28 = dArr2[i16];
                return d28 + (((dArr2[i17] - d28) * (d26 - d27)) / d19);
            }
            i16 = i17;
        }
        double[] dArr3 = this.f247054d;
        return dArr3[dArr3.length - 1];
    }
}
