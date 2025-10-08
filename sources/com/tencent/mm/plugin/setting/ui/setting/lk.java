package com.tencent.mm.plugin.setting.ui.setting;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckedTextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;

/* loaded from: classes9.dex */
public class lk extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final Cursor f151785d;

    /* renamed from: e, reason: collision with root package name */
    public final int f151786e;

    /* renamed from: f, reason: collision with root package name */
    public final int f151787f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ SettingsRingtoneUI f151788g;

    public lk(SettingsRingtoneUI settingsRingtoneUI, Cursor cursor) {
        this.f151788g = settingsRingtoneUI;
        this.f151786e = 0;
        this.f151787f = 0;
        this.f151785d = cursor;
        this.f151786e = cursor.getCount() + 1;
        this.f151787f = settingsRingtoneUI.getResources().getDimensionPixelSize(R.dimen.i_);
    }

    @Override // android.widget.Adapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public String getItem(int i16) {
        Cursor cursor = this.f151785d;
        return (cursor.isClosed() || !cursor.moveToPosition(i16 + (-1))) ? "" : cursor.getString(cursor.getColumnIndex(FFmpegMetadataRetriever.METADATA_KEY_TITLE));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f151786e;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        CheckedTextView checkedTextView = (CheckedTextView) this.f151788g.f151221g.inflate(R.layout.cjq, (ViewGroup) null);
        if (i16 == 0) {
            checkedTextView.setBackgroundResource(R.drawable.f38111q2);
            checkedTextView.setText(R.string.iui);
        } else if (i16 == this.f151786e - 1) {
            checkedTextView.setBackgroundResource(R.drawable.f38111q2);
            checkedTextView.setText(getItem(i16));
        } else {
            checkedTextView.setBackgroundResource(R.drawable.f38111q2);
            checkedTextView.setText(getItem(i16));
        }
        int i17 = this.f151787f;
        checkedTextView.setPadding(i17, 0, i17, 0);
        checkedTextView.setCheckMarkDrawable(R.drawable.axu);
        return checkedTextView;
    }
}
