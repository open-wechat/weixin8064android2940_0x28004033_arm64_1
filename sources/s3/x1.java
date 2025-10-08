package s3;

import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import android.text.Html;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public abstract class x1 {
    public static String a(CharSequence charSequence) {
        return Html.escapeHtml(charSequence);
    }

    public static void b(Intent intent, ArrayList<Uri> arrayList) {
        ClipData clipData = new ClipData(null, new String[]{intent.getType()}, new ClipData.Item(intent.getCharSequenceExtra("android.intent.extra.TEXT"), intent.getStringExtra("android.intent.extra.HTML_TEXT"), null, arrayList.get(0)));
        int size = arrayList.size();
        for (int i16 = 1; i16 < size; i16++) {
            clipData.addItem(new ClipData.Item(arrayList.get(i16)));
        }
        intent.setClipData(clipData);
        intent.addFlags(1);
    }

    public static void c(Intent intent) {
        intent.setClipData(null);
        intent.setFlags(intent.getFlags() & (-2));
    }
}
