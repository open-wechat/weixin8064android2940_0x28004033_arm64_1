package q55;

import android.os.Environment;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.ui.kk;
import com.tencent.mm.ui.widget.sortlist.DragSortListView;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;

/* loaded from: classes11.dex */
public class m {

    /* renamed from: b, reason: collision with root package name */
    public final File f333402b;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ DragSortListView f333406f;

    /* renamed from: a, reason: collision with root package name */
    public final StringBuilder f333401a = new StringBuilder();

    /* renamed from: c, reason: collision with root package name */
    public int f333403c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f333404d = 0;

    /* renamed from: e, reason: collision with root package name */
    public boolean f333405e = false;

    public m(DragSortListView dragSortListView) {
        this.f333406f = dragSortListView;
        File file = new File(Environment.getExternalStorageDirectory(), "dslv_state.txt");
        this.f333402b = file;
        if (file.exists()) {
            return;
        }
        try {
            if (!file.createNewFile()) {
                kk.b("mobeta", "creat file fail!! file already exist", new Object[0]);
            }
            kk.a("mobeta", "file created", new Object[0]);
        } catch (IOException e16) {
            kk.f("mobeta", "Could not create dslv_state.txt", new Object[0]);
            kk.a("mobeta", e16.getMessage(), new Object[0]);
        }
    }

    public void a() {
        BufferedWriter bufferedWriter;
        StringBuilder sb6 = this.f333401a;
        if (this.f333405e) {
            BufferedWriter bufferedWriter2 = null;
            try {
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f333402b, this.f333404d != 0), rv.f32703b));
            } catch (IOException unused) {
            } catch (Throwable th6) {
                th = th6;
            }
            try {
                bufferedWriter.write(sb6.toString());
                sb6.delete(0, sb6.length());
                bufferedWriter.flush();
                this.f333404d++;
                try {
                    bufferedWriter.close();
                } catch (IOException e16) {
                    kk.d("DragSortListView", e16, "IOException", new Object[0]);
                }
            } catch (IOException unused2) {
                bufferedWriter2 = bufferedWriter;
                if (bufferedWriter2 != null) {
                    try {
                        bufferedWriter2.close();
                    } catch (IOException e17) {
                        kk.d("DragSortListView", e17, "IOException", new Object[0]);
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                bufferedWriter2 = bufferedWriter;
                if (bufferedWriter2 != null) {
                    try {
                        bufferedWriter2.close();
                    } catch (IOException e18) {
                        kk.d("DragSortListView", e18, "IOException", new Object[0]);
                    }
                }
                throw th;
            }
        }
    }
}
