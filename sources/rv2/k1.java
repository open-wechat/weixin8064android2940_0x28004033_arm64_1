package rv2;

import android.content.ContentResolver;
import android.database.Cursor;
import android.provider.MediaStore;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class k1 {

    /* renamed from: b, reason: collision with root package name */
    public static k1 f349871b;

    /* renamed from: c, reason: collision with root package name */
    public static final Object f349872c = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final ContentResolver f349873a = com.tencent.mm.sdk.platformtools.a3.f181960a.getContentResolver();

    public static k1 b() {
        if (f349871b == null) {
            synchronized (f349872c) {
                if (f349871b == null) {
                    f349871b = new k1();
                }
            }
        }
        return f349871b;
    }

    public int a(LinkedList linkedList, long j16, long j17) {
        Cursor cursorQuery = this.f349873a.query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, new String[]{"_id"}, c(linkedList, j16, j17), null, null);
        if (cursorQuery == null || !cursorQuery.moveToNext()) {
            return 0;
        }
        int i16 = cursorQuery.getInt(0);
        cursorQuery.close();
        return i16;
    }

    public String c(LinkedList linkedList, long j16, long j17) {
        int i16;
        String string;
        Object[] objArr = new Object[6];
        int i17 = 0;
        objArr[0] = "bucket_display_name";
        if (x8.L0(linkedList)) {
            string = "()";
        } else {
            StringBuilder sb6 = new StringBuilder("(");
            int size = linkedList.size();
            while (true) {
                i16 = size - 1;
                if (i17 >= i16) {
                    break;
                }
                sb6.append("'" + ((String) linkedList.get(i17)) + "'");
                sb6.append(",");
                i17++;
            }
            sb6.append("'" + ((String) linkedList.get(i16)) + "'");
            sb6.append(")");
            string = sb6.toString();
        }
        objArr[1] = string;
        objArr[2] = "datetaken";
        objArr[3] = Long.valueOf(j16);
        objArr[4] = "datetaken";
        objArr[5] = Long.valueOf(j17);
        return String.format("%s in %s and %s<=%d AND %s>=%d", objArr);
    }
}
