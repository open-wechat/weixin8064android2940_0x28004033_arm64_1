package da5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.wcdb.core.PreparedStatement;
import com.tencent.wcdb.orm.Binding;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.orm.TableBinding;
import com.tencent.wcdb.winq.ColumnDef;
import com.tencent.wcdb.winq.ColumnType;
import com.tencent.wcdb.winq.StatementCreateIndex;
import gl.d4;

/* loaded from: classes10.dex */
public class h implements TableBinding {

    /* renamed from: a, reason: collision with root package name */
    public static final Binding f209651a;

    /* renamed from: b, reason: collision with root package name */
    public static final h f209652b;

    /* renamed from: c, reason: collision with root package name */
    public static final Field f209653c;

    /* renamed from: d, reason: collision with root package name */
    public static final Field f209654d;

    static {
        Binding binding = new Binding();
        f209651a = binding;
        h hVar = new h();
        f209652b = hVar;
        Field field = new Field(d4.COL_ID, hVar, 1, false, false);
        f209653c = field;
        binding.addColumnDef(new ColumnDef(field, ColumnType.Integer));
        binding.addIndex("FavTagInfo_id", true, new StatementCreateIndex().ifNotExist().indexedBy(field));
        Field field2 = new Field(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, hVar, 2, false, false);
        f209654d = field2;
        binding.addColumnDef(new ColumnDef(field2, ColumnType.Text));
        binding.addIndex("FavTagInfo_name", true, new StatementCreateIndex().ifNotExist().indexedBy(field2));
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Field[] allBindingFields() {
        return new Field[]{f209653c, f209654d};
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Binding baseBinding() {
        return f209651a;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void bindField(Object obj, Field field, int i16, PreparedStatement preparedStatement) {
        s sVar = (s) obj;
        int fieldId = field.getFieldId();
        if (fieldId == 1) {
            preparedStatement.bindInteger(sVar.f209736a, i16);
            return;
        }
        if (fieldId != 2) {
            return;
        }
        String str = sVar.f209737b;
        if (str != null) {
            preparedStatement.bindText(str, i16);
        } else {
            preparedStatement.bindNull(i16);
        }
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Class bindingType() {
        return s.class;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Object extractObject(Field[] fieldArr, PreparedStatement preparedStatement, Class cls) {
        s sVar = (s) cls.newInstance();
        int i16 = 0;
        for (Field field : fieldArr) {
            int fieldId = field.getFieldId();
            if (fieldId == 1) {
                sVar.f209736a = preparedStatement.getInt(i16);
            } else if (fieldId == 2 && preparedStatement.getColumnType(i16) != ColumnType.Null) {
                sVar.f209737b = preparedStatement.getText(i16);
            }
            i16++;
        }
        return sVar;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ boolean isAutoIncrement(Object obj) {
        return false;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ void setLastInsertRowId(Object obj, long j16) {
    }
}
