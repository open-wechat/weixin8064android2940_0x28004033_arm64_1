package t4;

import androidx.lifecycle.j1;
import androidx.lifecycle.l1;
import androidx.lifecycle.y;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import t0.o;

/* loaded from: classes11.dex */
public class g extends b {

    /* renamed from: a, reason: collision with root package name */
    public final y f360738a;

    /* renamed from: b, reason: collision with root package name */
    public final f f360739b;

    public g(y yVar, l1 l1Var) {
        this.f360738a = yVar;
        this.f360739b = (f) new j1(l1Var, f.f360735f).a(f.class);
    }

    @Override // t4.b
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        o oVar = this.f360739b.f360736d;
        if (oVar.h() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String str2 = str + "    ";
            for (int i16 = 0; i16 < oVar.h(); i16++) {
                c cVar = (c) oVar.i(i16);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(oVar.f(i16));
                printWriter.print(": ");
                printWriter.println(cVar.toString());
                printWriter.print(str2);
                printWriter.print("mId=");
                printWriter.print(cVar.f360726d);
                printWriter.print(" mArgs=");
                printWriter.println(cVar.f360727e);
                printWriter.print(str2);
                printWriter.print("mLoader=");
                androidx.loader.content.e eVar = cVar.f360728f;
                printWriter.println(eVar);
                eVar.dump(str2 + "  ", fileDescriptor, printWriter, strArr);
                if (cVar.f360730h != null) {
                    printWriter.print(str2);
                    printWriter.print("mCallbacks=");
                    printWriter.println(cVar.f360730h);
                    d dVar = cVar.f360730h;
                    dVar.getClass();
                    printWriter.print(str2 + "  ");
                    printWriter.print("mDeliveredData=");
                    printWriter.println(dVar.f360734f);
                }
                printWriter.print(str2);
                printWriter.print("mData=");
                printWriter.println(eVar.dataToString(cVar.getValue()));
                printWriter.print(str2);
                printWriter.print("mStarted=");
                printWriter.println(cVar.hasActiveObservers());
            }
        }
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder(128);
        sb6.append("LoaderManager{");
        sb6.append(Integer.toHexString(System.identityHashCode(this)));
        sb6.append(" in ");
        f4.b.a(this.f360738a, sb6);
        sb6.append("}}");
        return sb6.toString();
    }
}
