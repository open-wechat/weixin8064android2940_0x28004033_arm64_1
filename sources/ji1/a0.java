package ji1;

import android.graphics.Rect;
import android.view.View;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.R;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class a0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f280139a;

    static {
        HashMap map = new HashMap();
        f280139a = map;
        Integer numValueOf = Integer.valueOf(R.raw.file_float_ball_icon_word);
        map.put("doc", numValueOf);
        map.put("docx", numValueOf);
        Integer numValueOf2 = Integer.valueOf(R.raw.file_float_ball_icon_ppt);
        map.put("ppt", numValueOf2);
        map.put("pptx", numValueOf2);
        Integer numValueOf3 = Integer.valueOf(R.raw.file_float_ball_icon_excel);
        map.put("xls", numValueOf3);
        map.put("xlsx", numValueOf3);
        map.put("pdf", Integer.valueOf(R.raw.file_float_ball_icon_pdf));
        map.put("numbers", Integer.valueOf(R.raw.file_float_ball_icon_numbers));
        map.put("pages", Integer.valueOf(R.raw.file_float_ball_icon_pages));
        map.put("key", Integer.valueOf(R.raw.file_float_ball_icon_key));
        map.put("txt", Integer.valueOf(R.raw.file_float_ball_icon_txt));
        map.put(Platform.UNKNOWN, Integer.valueOf(R.raw.file_float_ball_icon_default));
        map.put("ofd", Integer.valueOf(R.raw.file_float_ball_icon_ofd));
    }

    public static boolean a(View view, int i16, int i17) {
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i18 = iArr[0];
        int i19 = iArr[1];
        return new Rect(i18, i19, view.getWidth() + i18, view.getHeight() + i19).contains(i16, i17);
    }

    public static Integer b(String str) {
        return (Integer) ((HashMap) f280139a).get(str);
    }
}
