package my0;

import com.tencent.mm.mm7zip.IOutCreateCallback;
import com.tencent.mm.mm7zip.IOutItemBase;
import com.tencent.mm.mm7zip.IOutItemZip;
import com.tencent.mm.mm7zip.ISequentialInStream;
import com.tencent.mm.mm7zip.impl.OutItemFactory;
import com.tencent.stubs.logger.Log;
import iy0.j;
import java.io.File;

/* loaded from: classes11.dex */
public class h implements IOutCreateCallback, a {

    /* renamed from: c */
    public static int f307713c = 0;

    /* renamed from: d */
    public static int f307714d = -1;

    /* renamed from: a */
    public final d[] f307715a;

    /* renamed from: b */
    public final String f307716b;

    public h(d[] dVarArr, String str) {
        this.f307715a = dVarArr;
        this.f307716b = str;
        int length = dVarArr.length / 4;
        f307714d = length;
        if (length < 4) {
            f307714d = 4;
        }
    }

    public void a() {
        d[] dVarArr = this.f307715a;
        for (int i16 = 0; i16 < dVarArr.length; i16++) {
            try {
                d dVar = dVarArr[i16];
                if (dVar != null) {
                    try {
                        b bVar = dVar.f307705b;
                        if (bVar != null) {
                            bVar.getClass();
                            dVarArr[i16].f307705b = null;
                        }
                    } catch (Exception e16) {
                        Log.i("Zip7MMMergeCallBack", "Zip7DiffCallBack, remove byteArrayStream = " + e16);
                    }
                    try {
                        iy0.h hVar = dVarArr[i16].f307706c;
                        if (hVar != null) {
                            hVar.close();
                            dVarArr[i16].f307706c = null;
                        }
                    } catch (Exception e17) {
                        Log.i("Zip7MMMergeCallBack", "Zip7DiffCallBack, remove byteArrayStream = " + e17);
                    }
                    dVarArr[i16].getClass();
                    dVarArr[i16] = null;
                }
            } catch (Exception e18) {
                Log.i("Zip7MMMergeCallBack", "Zip7DiffCallBack, destory destory = " + e18);
                return;
            }
        }
        Runtime.getRuntime().gc();
    }

    public void b(int i16, String str) {
        d[] dVarArr = this.f307715a;
        Log.i("Zip7MMMergeCallBack", "clearData = " + i16);
        try {
            d dVar = dVarArr[i16];
            if (dVar.f307705b != null) {
                dVar.f307705b = null;
            }
            dVar.getClass();
            dVarArr[i16] = null;
        } catch (Exception e16) {
            Log.i("Zip7MMMergeCallBack", "Zip7DiffCallBack, clearData byteArrayStream = " + e16);
        }
        int i17 = f307713c + 1;
        f307713c = i17;
        int i18 = f307714d;
        if (i18 <= 0 || i17 % i18 != 0) {
            return;
        }
        Log.i("Zip7MMMergeCallBack", "finishTask, finistask = " + f307713c + ", filePath = " + str + ", MAX_GC_TIME = " + f307714d);
        Runtime.getRuntime().gc();
        Log.i("Zip7MMMergeCallBack", "finishTask, finistask = " + f307713c + ", filePath = " + str + ", MAX_GC_TIME = " + f307714d);
    }

    @Override // com.tencent.mm.mm7zip.IOutCreateCallback
    public IOutItemBase getItemInformation(int i16, OutItemFactory outItemFactory) {
        IOutItemBase iOutItemBaseCreateOutItem = outItemFactory.createOutItem();
        d[] dVarArr = this.f307715a;
        iOutItemBaseCreateOutItem.setDataSize(Long.valueOf(dVarArr[i16].f307707d.f275080e));
        ((IOutItemZip) iOutItemBaseCreateOutItem).setPropertyPath(dVarArr[i16].f307704a);
        return iOutItemBaseCreateOutItem;
    }

    @Override // com.tencent.mm.mm7zip.IOutCreateCallback
    public ISequentialInStream getStream(int i16) {
        iy0.h hVar;
        d[] dVarArr = this.f307715a;
        iy0.h hVar2 = null;
        try {
            iy0.h hVar3 = new iy0.h(new File(this.f307716b));
            try {
                dVarArr[i16].f307706c = hVar3;
                hVar = hVar3;
            } catch (Exception unused) {
                hVar2 = hVar3;
                hVar = hVar2;
                d dVar = dVarArr[i16];
                String str = this.f307716b;
                j jVar = dVar.f307707d;
                dVar.f307705b = new b(str, (int) jVar.f275079d, (int) jVar.f275080e, hVar, this, i16);
                d dVar2 = dVarArr[i16];
                b bVar = dVar2.f307705b;
                bVar.f307698o = dVar2.f307704a;
                return bVar;
            }
        } catch (Exception unused2) {
        }
        d dVar3 = dVarArr[i16];
        String str2 = this.f307716b;
        j jVar2 = dVar3.f307707d;
        dVar3.f307705b = new b(str2, (int) jVar2.f275079d, (int) jVar2.f275080e, hVar, this, i16);
        d dVar22 = dVarArr[i16];
        b bVar2 = dVar22.f307705b;
        bVar2.f307698o = dVar22.f307704a;
        return bVar2;
    }

    @Override // com.tencent.mm.mm7zip.IProgress
    public void setCompleted(long j16) {
    }

    @Override // com.tencent.mm.mm7zip.IOutCreateCallback
    public void setOperationResult(boolean z16) {
    }

    @Override // com.tencent.mm.mm7zip.IProgress
    public void setTotal(long j16) {
    }
}
