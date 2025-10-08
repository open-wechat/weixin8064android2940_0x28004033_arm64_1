package qt2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class p extends androidx.recyclerview.widget.h3 {
    public p(View view) {
        super(view);
        TextView textView = (TextView) view.findViewById(R.id.jec);
        if (ft2.p0.j().f233543f == 4) {
            textView.setText(R.string.f48040fk2);
            return;
        }
        if (ft2.p0.j().f233544g == 2 || ft2.p0.j().f233543f == 13) {
            textView.setText(R.string.f48042fk4);
        } else if (ft2.p0.j().f233544g == 1) {
            textView.setText(R.string.f48041fk3);
        } else if (ft2.p0.j().f233544g == 3) {
            textView.setText(R.string.f48040fk2);
        }
    }
}
